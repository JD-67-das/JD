package com.example.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class TopicPriority(
    val label: String,
    val shortLabel: String,
    val stars: Int,
    val description: String
) {
    VERY_IMPORTANT(
        label = "VERY IMPORTANT",
        shortLabel = "HIGH YIELD",
        stars = 3,
        description = "High-priority RGUHS exam topic (frequently asked in 10M/5M)"
    ),
    IMPORTANT(
        label = "IMPORTANT",
        shortLabel = "MUST PREPARE",
        stars = 2,
        description = "Core PCI syllabus topic asked regularly in university exams"
    ),
    MODERATE(
        label = "MODERATE",
        shortLabel = "MODERATE",
        stars = 1,
        description = "Prepare after mastering very important & important topics"
    ),
    EXTRA(
        label = "EXTRA",
        shortLabel = "EXTRA",
        stars = 0,
        description = "Additional conceptual enrichment & MCQ depth"
    )
}

data class TopicSection(
    val heading: String,
    val bullets: List<String>
)

data class StudyTopic(
    val id: String,
    val subjectCode: String,
    val unitNumber: Int,
    val title: String,
    val priority: TopicPriority,
    val rguhsFrequency: String,
    val syllabusCoverage: String,
    val sections: List<TopicSection>,
    val examTip: String
)

data class ExamQuestion(
    val id: String,
    val subjectCode: String,
    val unitNumber: Int,
    val marks: Int, // 10, 5, or 2
    val question: String,
    val priority: TopicPriority,
    val rguhsYears: String,
    val answerOutline: List<String>
)

data class ShortNote(
    val id: String,
    val title: String,
    val priority: TopicPriority,
    val rguhsYears: String,
    val points: List<String>
)

data class McqQuestion(
    val id: String,
    val subjectCode: String,
    val unitNumber: Int,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class StudyUnit(
    val subjectCode: String,
    val unitNumber: Int,
    val title: String,
    val hoursAllotted: Int,
    val syllabusSummary: String,
    val topics: List<StudyTopic>,
    val tenMarkQuestions: List<ExamQuestion>,
    val fiveMarkQuestions: List<ExamQuestion>,
    val twoMarkQuestions: List<ExamQuestion>,
    val shortNotes: List<ShortNote>,
    val mcqs: List<McqQuestion>,
    val quickRevisionNotes: List<String>
)

data class Subject(
    val code: String,
    val title: String,
    val shortTitle: String,
    val subtitle: String,
    val accentColorHex: Long,
    val units: List<StudyUnit>
) {
    val totalTopics: Int get() = units.sumOf { it.topics.size }
    val highYieldCount: Int
        get() = units.sumOf { u -> u.topics.count { it.priority == TopicPriority.VERY_IMPORTANT } }
}

data class PreviousYearPaper(
    val id: String,
    val subjectCode: String,
    val subjectTitle: String,
    val examSession: String,
    val totalMarks: Int,
    val duration: String,
    val longEssays: List<String>,   // 2 x 10 = 20 marks (answer any 2 of 3)
    val shortEssays: List<String>,  // 7 x 5 = 35 marks (answer any 7 of 9)
    val shortAnswers: List<String>  // 10 x 2 = 20 marks
)

// --- Firestore Persisted Models (Strict 1:1 Parity with firestore.rules) ---

@Keep
@IgnoreExtraProperties
data class UserStudyProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "B.Pharm Scholar",
    val dailyTargetMinutes: Long = 60L,
    val dailyTopicsGoal: Long = 3L,
    val currentStreak: Long = 1L,
    val longestStreak: Long = 1L,
    val lastStudyDate: String = "",
    val todayMinutesStudied: Long = 0L,
    val todayTopicsCompleted: Long = 0L,
    val lastSubjectCode: String = "BP501T",
    val lastUnitNumber: Long = 1L,
    val lastTopicId: String = "bp501t_u1_t1",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class TopicProgress(
    @DocumentId val id: String = "",
    val userId: String = "",
    val topicId: String = "",
    val subjectCode: String = "",
    val unitNumber: Long = 1L,
    val completed: Boolean = false,
    val bookmarked: Boolean = false,
    val revisedCount: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class TestAttempt(
    @DocumentId val id: String = "",
    val userId: String = "",
    val testTitle: String = "",
    val testType: String = "UNIT_TEST",
    val subjectCode: String = "BP501T",
    val unitNumber: Long = 1L,
    val score: Long = 0L,
    val totalQuestions: Long = 1L,
    val timeSpentSeconds: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class RevisionReminder(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "",
    val subjectCode: String = "ALL",
    val scheduleTime: String = "08:00 PM",
    val frequency: String = "DAILY",
    val enabled: Boolean = true,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)
