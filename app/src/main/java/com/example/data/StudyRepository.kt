package com.example.data

import android.content.Context
import com.example.R
import com.example.model.RevisionReminder
import com.example.model.TestAttempt
import com.example.model.TopicProgress
import com.example.model.UserStudyProfile
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class StudyRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
    }

    private fun todayIsoDate(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return sdf.format(Date())
    }

    fun observeUserProfile(userId: String): Flow<UserStudyProfile?> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user mismatch" }
        val docRef = db.collection("users").document(userId)
        emitAll(
            docRef.snapshots()
                .map { snapshot ->
                    if (snapshot.exists()) {
                        snapshot.toObject(
                            UserStudyProfile::class.java,
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        )
                    } else null
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exceptionToLog, OperationType.GET, docRef.path)
                    }
                    throw error
                }
        )
    }

    suspend fun ensureUserProfile(displayName: String): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid)
            docPath = docRef.path
            val snapshot = docRef.get().await()
            val today = todayIsoDate()
            val safeName = displayName.trim().ifBlank { "B.Pharm Scholar" }.take(80)

            if (!snapshot.exists()) {
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to safeName,
                    "dailyTargetMinutes" to 60L,
                    "dailyTopicsGoal" to 3L,
                    "currentStreak" to 1L,
                    "longestStreak" to 1L,
                    "lastStudyDate" to today,
                    "todayMinutesStudied" to 0L,
                    "todayTopicsCompleted" to 0L,
                    "lastSubjectCode" to "BP501T",
                    "lastUnitNumber" to 1L,
                    "lastTopicId" to "bp501t_u1_t1",
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            } else {
                val lastDate = snapshot.getString("lastStudyDate") ?: ""
                if (lastDate != today) {
                    val currentStreak = snapshot.getLong("currentStreak") ?: 0L
                    val longestStreak = snapshot.getLong("longestStreak") ?: 0L
                    val nextStreak = if (isYesterday(lastDate, today)) currentStreak + 1L else 1L
                    val nextLongest = maxOf(longestStreak, nextStreak)
                    docRef.update(
                        mapOf(
                            "lastStudyDate" to today,
                            "currentStreak" to nextStreak.coerceIn(0L, 3650L),
                            "longestStreak" to nextLongest.coerceIn(0L, 3650L),
                            "todayMinutesStudied" to 0L,
                            "todayTopicsCompleted" to 0L,
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    ).await()
                }
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    private fun isYesterday(lastIso: String, todayIso: String): Boolean {
        return try {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            val last = sdf.parse(lastIso)?.time ?: return false
            val today = sdf.parse(todayIso)?.time ?: return false
            val diffDays = (today - last) / (1000L * 60L * 60L * 24L)
            diffDays == 1L
        } catch (_: Exception) {
            false
        }
    }

    suspend fun updateDailyTargets(targetMinutes: Long, topicsGoal: Long): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            val clampedMinutes = targetMinutes.coerceIn(15L, 480L)
            val clampedTopics = topicsGoal.coerceIn(1L, 20L)
            val docRef = db.collection("users").document(uid)
            docPath = docRef.path
            docRef.update(
                mapOf(
                    "dailyTargetMinutes" to clampedMinutes,
                    "dailyTopicsGoal" to clampedTopics,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updateLastStudied(
        subjectCode: String,
        unitNumber: Int,
        topicId: String,
        addMinutes: Long = 0L
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid)
            docPath = docRef.path
            val snapshot = docRef.get().await()
            if (!snapshot.exists()) return Result.success(Unit)

            val currentMinutes = snapshot.getLong("todayMinutesStudied") ?: 0L
            val nextMinutes = (currentMinutes + addMinutes).coerceIn(0L, 1440L)

            docRef.update(
                mapOf(
                    "lastSubjectCode" to subjectCode.take(20),
                    "lastUnitNumber" to unitNumber.toLong().coerceIn(0L, 5L),
                    "lastTopicId" to topicId.take(80),
                    "todayMinutesStudied" to nextMinutes,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    fun observeTopicProgress(userId: String): Flow<List<TopicProgress>> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user mismatch" }
        val colRef = db.collection("users").document(userId).collection("topicProgress")
        emitAll(
            colRef.snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        TopicProgress::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, colRef.path)
                    }
                    throw error
                }
        )
    }

    suspend fun toggleTopicCompleted(
        topicId: String,
        subjectCode: String,
        unitNumber: Int,
        currentlyCompleted: Boolean,
        currentlyBookmarked: Boolean,
        currentRevisedCount: Long
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/topicProgress/$topicId"
        return try {
            val uid = requireUserId()
            require(topicId.isNotBlank()) { "Topic ID cannot be blank" }
            val newCompleted = !currentlyCompleted
            val docRef = db.collection("users").document(uid)
                .collection("topicProgress").document(topicId)
            docPath = docRef.path
            val snapshot = docRef.get().await()
            val nextRevised = if (newCompleted) (currentRevisedCount + 1L).coerceAtMost(999L) else currentRevisedCount

            if (!snapshot.exists()) {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "topicId" to topicId,
                        "subjectCode" to subjectCode,
                        "unitNumber" to unitNumber.toLong().coerceIn(1L, 5L),
                        "completed" to newCompleted,
                        "bookmarked" to currentlyBookmarked,
                        "revisedCount" to nextRevised,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                docRef.update(
                    mapOf(
                        "completed" to newCompleted,
                        "revisedCount" to nextRevised,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }

            // Update daily topic counter on user profile safely
            val userDocRef = db.collection("users").document(uid)
            val userSnap = userDocRef.get().await()
            if (userSnap.exists()) {
                val todayCount = userSnap.getLong("todayTopicsCompleted") ?: 0L
                val updatedCount = if (newCompleted) (todayCount + 1L).coerceAtMost(200L) else (todayCount - 1L).coerceAtLeast(0L)
                val todayMins = userSnap.getLong("todayMinutesStudied") ?: 0L
                val updatedMins = if (newCompleted) (todayMins + 10L).coerceAtMost(1440L) else todayMins
                userDocRef.update(
                    mapOf(
                        "todayTopicsCompleted" to updatedCount,
                        "todayMinutesStudied" to updatedMins,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun toggleTopicBookmarked(
        topicId: String,
        subjectCode: String,
        unitNumber: Int,
        currentlyCompleted: Boolean,
        currentlyBookmarked: Boolean,
        currentRevisedCount: Long
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/topicProgress/$topicId"
        return try {
            val uid = requireUserId()
            require(topicId.isNotBlank()) { "Topic ID cannot be blank" }
            val newBookmarked = !currentlyBookmarked
            val docRef = db.collection("users").document(uid)
                .collection("topicProgress").document(topicId)
            docPath = docRef.path
            val snapshot = docRef.get().await()

            if (!snapshot.exists()) {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "topicId" to topicId,
                        "subjectCode" to subjectCode,
                        "unitNumber" to unitNumber.toLong().coerceIn(1L, 5L),
                        "completed" to currentlyCompleted,
                        "bookmarked" to newBookmarked,
                        "revisedCount" to currentRevisedCount.coerceIn(0L, 999L),
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                docRef.update(
                    mapOf(
                        "bookmarked" to newBookmarked,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    fun observeTestAttempts(userId: String): Flow<List<TestAttempt>> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user mismatch" }
        val colRef = db.collection("users").document(userId).collection("testAttempts")
        emitAll(
            colRef.orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        TestAttempt::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, colRef.path)
                    }
                    throw error
                }
        )
    }

    suspend fun recordTestAttempt(
        testTitle: String,
        testType: String,
        subjectCode: String,
        unitNumber: Int,
        score: Int,
        totalQuestions: Int,
        timeSpentSeconds: Int
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/testAttempts"
        return try {
            val uid = requireUserId()
            val safeTotal = totalQuestions.coerceIn(1, 200)
            val safeScore = score.coerceIn(0, safeTotal)
            val safeTime = timeSpentSeconds.coerceIn(0, 18000)
            val docRef = db.collection("users").document(uid)
                .collection("testAttempts").document()
            docPath = docRef.path
            docRef.set(
                mapOf(
                    "userId" to uid,
                    "testTitle" to testTitle.trim().ifBlank { "Practice Test" }.take(120),
                    "testType" to if (testType == "MOCK_TEST") "MOCK_TEST" else "UNIT_TEST",
                    "subjectCode" to subjectCode,
                    "unitNumber" to unitNumber.toLong().coerceIn(0L, 5L),
                    "score" to safeScore.toLong(),
                    "totalQuestions" to safeTotal.toLong(),
                    "timeSpentSeconds" to safeTime.toLong(),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()

            // Credit study minutes to user profile
            val userDocRef = db.collection("users").document(uid)
            val userSnap = userDocRef.get().await()
            if (userSnap.exists()) {
                val minsEarned = (safeTime / 60L).coerceAtLeast(2L)
                val currentMins = userSnap.getLong("todayMinutesStudied") ?: 0L
                userDocRef.update(
                    mapOf(
                        "todayMinutesStudied" to (currentMins + minsEarned).coerceIn(0L, 1440L),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    fun observeReminders(userId: String): Flow<List<RevisionReminder>> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user mismatch" }
        val colRef = db.collection("users").document(userId).collection("reminders")
        emitAll(
            colRef.orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        RevisionReminder::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, colRef.path)
                    }
                    throw error
                }
        )
    }

    suspend fun addReminder(
        title: String,
        subjectCode: String,
        scheduleTime: String,
        frequency: String
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/reminders"
        return try {
            val uid = requireUserId()
            val cleanTitle = title.trim().take(120)
            require(cleanTitle.isNotEmpty()) { "Reminder title cannot be empty" }
            val cleanFreq = if (frequency in listOf("DAILY", "EXAM_COUNTDOWN", "WEEKEND")) frequency else "DAILY"
            val docRef = db.collection("users").document(uid)
                .collection("reminders").document()
            docPath = docRef.path
            docRef.set(
                mapOf(
                    "userId" to uid,
                    "title" to cleanTitle,
                    "subjectCode" to subjectCode,
                    "scheduleTime" to scheduleTime.trim().ifBlank { "08:00 PM" }.take(30),
                    "frequency" to cleanFreq,
                    "enabled" to true,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun toggleReminder(reminderId: String, enabled: Boolean): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/reminders/$reminderId"
        return try {
            val uid = requireUserId()
            require(reminderId.isNotBlank()) { "Reminder ID cannot be blank" }
            val docRef = db.collection("users").document(uid)
                .collection("reminders").document(reminderId)
            docPath = docRef.path
            docRef.update(
                mapOf(
                    "enabled" to enabled,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteReminder(reminderId: String): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/reminders/$reminderId"
        return try {
            val uid = requireUserId()
            require(reminderId.isNotBlank()) { "Reminder ID cannot be blank" }
            val docRef = db.collection("users").document(uid)
                .collection("reminders").document(reminderId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }
}
