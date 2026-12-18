package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.RguhsContentProvider
import com.example.data.StudyRepository
import com.example.model.RevisionReminder
import com.example.model.TestAttempt
import com.example.model.TopicProgress
import com.example.model.UserStudyProfile
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

class StudyViewModel(
    private val repository: StudyRepository,
    private val currentUserId: String,
    private val userDisplayName: String
) : ViewModel() {

    private val _actionMessage = MutableStateFlow<String?>(null)
    val actionMessage: StateFlow<String?> = _actionMessage.asStateFlow()

    val profileState: StateFlow<UiState<UserStudyProfile?>> =
        repository.observeUserProfile(currentUserId)
            .map<UserStudyProfile?, UiState<UserStudyProfile?>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing profile", rootError)
                emit(UiState.Error(rootError.message ?: "Failed to load profile"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = UiState.Loading
            )

    val topicProgressState: StateFlow<UiState<Map<String, TopicProgress>>> =
        repository.observeTopicProgress(currentUserId)
            .map<List<TopicProgress>, UiState<Map<String, TopicProgress>>> { list ->
                UiState.Success(list.associateBy { it.topicId })
            }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing topic progress", rootError)
                emit(UiState.Error(rootError.message ?: "Failed to load topic progress"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = UiState.Loading
            )

    val testAttemptsState: StateFlow<UiState<List<TestAttempt>>> =
        repository.observeTestAttempts(currentUserId)
            .map<List<TestAttempt>, UiState<List<TestAttempt>>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing test attempts", rootError)
                emit(UiState.Error(rootError.message ?: "Failed to load test attempts"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = UiState.Loading
            )

    val remindersState: StateFlow<UiState<List<RevisionReminder>>> =
        repository.observeReminders(currentUserId)
            .map<List<RevisionReminder>, UiState<List<RevisionReminder>>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing reminders", rootError)
                emit(UiState.Error(rootError.message ?: "Failed to load reminders"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = UiState.Loading
            )

    init {
        viewModelScope.launch {
            val result = repository.ensureUserProfile(userDisplayName)
            if (result.isFailure) {
                _actionMessage.value = "Could not sync study profile: ${result.exceptionOrNull()?.localizedMessage}"
            }
        }
    }

    fun clearMessage() {
        _actionMessage.value = null
    }

    fun markTopicOpened(subjectCode: String, unitNumber: Int, topicId: String) {
        viewModelScope.launch {
            repository.updateLastStudied(subjectCode, unitNumber, topicId, addMinutes = 2L)
        }
    }

    fun toggleTopicCompleted(topicId: String) {
        val topic = RguhsContentProvider.getTopic(topicId) ?: return
        val progressMap = (topicProgressState.value as? UiState.Success)?.data ?: emptyMap()
        val existing = progressMap[topicId]
        val wasCompleted = existing?.completed ?: false
        val wasBookmarked = existing?.bookmarked ?: false
        val revisedCount = existing?.revisedCount ?: 0L

        viewModelScope.launch {
            val res = repository.toggleTopicCompleted(
                topicId = topic.id,
                subjectCode = topic.subjectCode,
                unitNumber = topic.unitNumber,
                currentlyCompleted = wasCompleted,
                currentlyBookmarked = wasBookmarked,
                currentRevisedCount = revisedCount
            )
            _actionMessage.value = if (res.isSuccess) {
                if (!wasCompleted) "Topic marked completed (+10 study mins)" else "Topic marked incomplete"
            } else {
                "Failed to update progress"
            }
        }
    }

    fun toggleTopicBookmarked(topicId: String) {
        val topic = RguhsContentProvider.getTopic(topicId) ?: return
        val progressMap = (topicProgressState.value as? UiState.Success)?.data ?: emptyMap()
        val existing = progressMap[topicId]
        val wasCompleted = existing?.completed ?: false
        val wasBookmarked = existing?.bookmarked ?: false
        val revisedCount = existing?.revisedCount ?: 0L

        viewModelScope.launch {
            val res = repository.toggleTopicBookmarked(
                topicId = topic.id,
                subjectCode = topic.subjectCode,
                unitNumber = topic.unitNumber,
                currentlyCompleted = wasCompleted,
                currentlyBookmarked = wasBookmarked,
                currentRevisedCount = revisedCount
            )
            _actionMessage.value = if (res.isSuccess) {
                if (!wasBookmarked) "Added to revision bookmarks" else "Removed from bookmarks"
            } else {
                "Failed to update bookmark"
            }
        }
    }

    fun updateDailyTargets(minutes: Long, topicsGoal: Long) {
        viewModelScope.launch {
            val res = repository.updateDailyTargets(minutes, topicsGoal)
            _actionMessage.value = if (res.isSuccess) {
                "Daily study target updated"
            } else {
                "Unable to update target"
            }
        }
    }

    fun recordTestAttempt(
        testTitle: String,
        testType: String,
        subjectCode: String,
        unitNumber: Int,
        score: Int,
        totalQuestions: Int,
        timeSpentSeconds: Int
    ) {
        viewModelScope.launch {
            val res = repository.recordTestAttempt(
                testTitle = testTitle,
                testType = testType,
                subjectCode = subjectCode,
                unitNumber = unitNumber,
                score = score,
                totalQuestions = totalQuestions,
                timeSpentSeconds = timeSpentSeconds
            )
            if (res.isFailure) {
                _actionMessage.value = "Failed to save test score"
            }
        }
    }

    fun addReminder(
        title: String,
        subjectCode: String,
        scheduleTime: String,
        frequency: String
    ) {
        if (title.isBlank()) {
            _actionMessage.value = "Enter a reminder title"
            return
        }
        viewModelScope.launch {
            val res = repository.addReminder(title, subjectCode, scheduleTime, frequency)
            _actionMessage.value = if (res.isSuccess) {
                "Revision reminder added"
            } else {
                "Could not save reminder"
            }
        }
    }

    fun toggleReminder(reminderId: String, enabled: Boolean) {
        viewModelScope.launch {
            val res = repository.toggleReminder(reminderId, enabled)
            if (res.isFailure) {
                _actionMessage.value = "Could not update reminder"
            }
        }
    }

    fun deleteReminder(reminderId: String) {
        viewModelScope.launch {
            val res = repository.deleteReminder(reminderId)
            _actionMessage.value = if (res.isSuccess) "Reminder deleted" else "Could not delete reminder"
        }
    }

    private companion object {
        const val TAG = "StudyVM"
        const val STOP_TIMEOUT_MILLIS = 5000L
    }
}
