package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.Alarm
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.TrackChanges
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.RguhsContentProvider
import com.example.model.RevisionReminder
import com.example.model.Subject
import com.example.model.TopicProgress
import com.example.model.UserStudyProfile
import com.example.ui.components.CosmicProgressBar
import com.example.ui.components.CosmicStarfieldCanvas
import com.example.ui.components.SectionHeaderWithStar
import com.example.ui.components.SubjectIconBadge
import com.example.ui.components.subjectAccentColor
import com.example.ui.theme.CosmicMidnight
import com.example.ui.theme.CosmicNavy
import com.example.ui.theme.ElectricIndigo
import com.example.ui.theme.PharmaTeal
import com.example.ui.theme.PharmaTealBright
import com.example.ui.theme.StarlightGold
import com.example.ui.theme.StarlightGoldBright
import kotlin.math.roundToInt

@Composable
fun HomeDashboardScreen(
    profile: UserStudyProfile?,
    topicProgressMap: Map<String, TopicProgress>,
    reminders: List<RevisionReminder>,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onSignOutClick: () -> Unit,
    onOpenSubject: (String) -> Unit,
    onContinueLearning: (subjectCode: String, unitNumber: Int, topicId: String) -> Unit,
    onOpenImportantQuestions: () -> Unit,
    onOpenPyqs: () -> Unit,
    onOpenMockTests: () -> Unit,
    onOpenReminders: () -> Unit,
    onToggleReminder: (String, Boolean) -> Unit,
    onUpdateDailyTarget: (minutes: Long, topicsGoal: Long) -> Unit,
    contentPadding: PaddingValues = PaddingValues()
) {
    val subjects = RguhsContentProvider.subjects
    val totalTopics = RguhsContentProvider.allTopics.size
    val completedTopicsCount = topicProgressMap.values.count { it.completed }
    val overallProgress = if (totalTopics > 0) completedTopicsCount.toFloat() / totalTopics else 0f

    val studentName = profile?.displayName?.ifBlank { "Scholar" } ?: "Scholar"
    val streakDays = profile?.currentStreak ?: 1L
    val longestStreak = profile?.longestStreak ?: 1L
    val targetMins = profile?.dailyTargetMinutes ?: 60L
    val studiedMins = profile?.todayMinutesStudied ?: 0L
    val lastSubjectCode = profile?.lastSubjectCode?.ifBlank { "BP501T" } ?: "BP501T"
    val lastUnitNum = (profile?.lastUnitNumber ?: 1L).toInt().coerceIn(1, 5)
    val lastTopicId = profile?.lastTopicId?.ifBlank { "bp501t_u1_t1" } ?: "bp501t_u1_t1"
    val continueTopicTitle = RguhsContentProvider.getTopic(lastTopicId)?.title
        ?: "H1-Receptor Antagonists & SAR"

    var showTargetDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = contentPadding.calculateTopPadding() + 12.dp,
            bottom = contentPadding.calculateBottomPadding() + 24.dp
        ),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // 1. Welcome Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Pharma PW",
                            style = MaterialTheme.typography.labelMedium,
                            color = ElectricIndigo
                        )
                        Spacer(Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = StarlightGold,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = "RGUHS OLD PCI",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = "Welcome, $studentName",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "Study Smart. Revise Better. Score Higher.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onToggleTheme,
                        modifier = Modifier.testTag("theme_toggle_button")
                    ) {
                        Icon(
                            imageVector = if (isDarkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                            contentDescription = if (isDarkTheme) "Switch to light mode" else "Switch to cosmic dark mode",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    IconButton(
                        onClick = onSignOutClick,
                        modifier = Modifier.testTag("sign_out_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Logout,
                            contentDescription = "Sign out",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // 2. Cosmic Semester 5 Progress Tracker & Continue Learning Hero Card
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(CosmicMidnight, CosmicNavy, Color(0xFF202A63))
                        )
                    )
                    .border(1.dp, Color.White.copy(alpha = 0.14f), RoundedCornerShape(24.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_cosmic_hero),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    alpha = 0.38f,
                    modifier = Modifier.matchParentSize()
                )
                CosmicStarfieldCanvas(
                    modifier = Modifier.matchParentSize(),
                    showOrbits = true
                )

                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = StarlightGoldBright.copy(alpha = 0.18f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Star,
                                    contentDescription = null,
                                    tint = StarlightGoldBright,
                                    modifier = Modifier.size(13.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    text = "SEMESTER 5 TRACKER",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = StarlightGoldBright
                                )
                            }
                        }

                        Text(
                            text = "${(overallProgress * 100).roundToInt()}%",
                            style = MaterialTheme.typography.headlineSmall,
                            color = PharmaTealBright
                        )
                    }

                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "$completedTopicsCount of $totalTopics High-Yield Topics Mastered",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White
                    )
                    Spacer(Modifier.height(10.dp))
                    CosmicProgressBar(
                        progress = overallProgress,
                        accentColor = StarlightGoldBright,
                        secondaryColor = PharmaTealBright,
                        trackColor = Color.White.copy(alpha = 0.16f)
                    )

                    Spacer(Modifier.height(16.dp))
                    Surface(
                        color = Color.White.copy(alpha = 0.10f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, Color.White.copy(alpha = 0.14f), RoundedCornerShape(16.dp))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "CONTINUE LEARNING • $lastSubjectCode UNIT $lastUnitNum",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = PharmaTealBright
                                )
                                Spacer(Modifier.height(2.dp))
                                Text(
                                    text = continueTopicTitle,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = Color.White,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Spacer(Modifier.width(10.dp))
                            Button(
                                onClick = {
                                    onContinueLearning(lastSubjectCode, lastUnitNum, lastTopicId)
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = PharmaTeal,
                                    contentColor = Color.White
                                ),
                                shape = RoundedCornerShape(12.dp),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                                modifier = Modifier.testTag("continue_learning_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.PlayArrow,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text("Resume", style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }
            }
        }

        // 3. Stats Row: Topics Completed, Daily Study Target, Daily Study Streak
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                DashboardStatCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Rounded.CheckCircle,
                    iconTint = PharmaTeal,
                    value = "$completedTopicsCount/$totalTopics",
                    label = "Topics Done"
                )
                DashboardStatCard(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("daily_target_card")
                        .clickable { showTargetDialog = true },
                    icon = Icons.Rounded.TrackChanges,
                    iconTint = ElectricIndigo,
                    value = "${studiedMins}/${targetMins}m",
                    label = "Daily Target",
                    trailingIcon = Icons.Rounded.Edit
                )
                DashboardStatCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Rounded.LocalFireDepartment,
                    iconTint = StarlightGold,
                    value = "${streakDays}d",
                    label = "Best ${longestStreak}d"
                )
            }
        }

        // 4. Exam Prep Shortcuts: Important Questions, PYQs, Mock Tests
        item {
            SectionHeaderWithStar(
                title = "Exam Prep Command Center",
                subtitle = "Verified RGUHS question bank, past papers & timed tests"
            )
            Spacer(Modifier.height(12.dp))
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    ExamShortcutCard(
                        title = "Important Questions",
                        subtitle = "10M • 5M • 2M Bank",
                        icon = Icons.Rounded.Star,
                        accent = Color(0xFFDC2626),
                        tag = "important_questions_shortcut",
                        onClick = onOpenImportantQuestions
                    )
                }
                item {
                    ExamShortcutCard(
                        title = "Previous Papers",
                        subtitle = "RGUHS 75-Mark QPs",
                        icon = Icons.Rounded.Description,
                        accent = ElectricIndigo,
                        tag = "pyq_papers_shortcut",
                        onClick = onOpenPyqs
                    )
                }
                item {
                    ExamShortcutCard(
                        title = "Mock Tests",
                        subtitle = "Timed MCQ Practice",
                        icon = Icons.Rounded.Quiz,
                        accent = PharmaTeal,
                        tag = "mock_tests_shortcut",
                        onClick = onOpenMockTests
                    )
                }
            }
        }

        // 5. Five Subjects (BP501T - BP505T)
        item {
            SectionHeaderWithStar(
                title = "Semester 5 Subjects",
                subtitle = "Old PCI Syllabus • 5 Theory Subjects (25 Units)"
            )
        }

        items(subjects, key = { it.code }) { subject ->
            SubjectDashboardCard(
                subject = subject,
                topicProgressMap = topicProgressMap,
                onClick = { onOpenSubject(subject.code) }
            )
        }

        // 6. Revision Reminders Card
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SectionHeaderWithStar(
                    title = "Revision Reminders",
                    subtitle = "Stay consistent before RGUHS exams",
                    modifier = Modifier.weight(1f)
                )
                TextButton(
                    onClick = onOpenReminders,
                    modifier = Modifier.testTag("manage_reminders_button")
                ) {
                    Text("Manage")
                    Spacer(Modifier.width(2.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = androidx.compose.foundation.BorderStroke(
                    1.dp,
                    MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)
                )
            ) {
                if (reminders.isEmpty()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Alarm,
                            contentDescription = null,
                            tint = StarlightGold,
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "No revision reminders scheduled yet",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = "Set a daily reminder for Med Chem SAR or Bioassays.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(10.dp))
                        OutlinedButton(onClick = onOpenReminders) {
                            Text("Add Reminder")
                        }
                    }
                } else {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        reminders.take(3).forEach { rem ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = rem.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = "${rem.subjectCode} • ${rem.scheduleTime} (${rem.frequency})",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Switch(
                                    checked = rem.enabled,
                                    onCheckedChange = { onToggleReminder(rem.id, it) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showTargetDialog) {
        var minsSlider by remember { mutableFloatStateOf(targetMins.toFloat().coerceIn(15f, 240f)) }
        var topicsSlider by remember {
            mutableFloatStateOf((profile?.dailyTopicsGoal ?: 3L).toFloat().coerceIn(1f, 10f))
        }
        AlertDialog(
            onDismissRequest = { showTargetDialog = false },
            title = { Text("Daily Study Target") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Column {
                        Text(
                            text = "Daily Study Time: ${minsSlider.roundToInt()} mins",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Slider(
                            value = minsSlider,
                            onValueChange = { minsSlider = it },
                            valueRange = 15f..240f,
                            steps = 14
                        )
                    }
                    Column {
                        Text(
                            text = "Daily Topics Goal: ${topicsSlider.roundToInt()} topics",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Slider(
                            value = topicsSlider,
                            onValueChange = { topicsSlider = it },
                            valueRange = 1f..10f,
                            steps = 8
                        )
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    onUpdateDailyTarget(
                        minsSlider.roundToInt().toLong(),
                        topicsSlider.roundToInt().toLong()
                    )
                    showTargetDialog = false
                }) {
                    Text("Save Target")
                }
            },
            dismissButton = {
                TextButton(onClick = { showTargetDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun DashboardStatCard(
    icon: ImageVector,
    iconTint: Color,
    value: String,
    label: String,
    modifier: Modifier = Modifier,
    trailingIcon: ImageVector? = null
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)
        )
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(iconTint.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        tint = iconTint,
                        modifier = Modifier.size(18.dp)
                    )
                }
                if (trailingIcon != null) {
                    Icon(
                        imageVector = trailingIcon,
                        contentDescription = "Edit $label",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
            Spacer(Modifier.height(10.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun ExamShortcutCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    tag: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(166.dp)
            .testTag(tag)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(1.dp, accent.copy(alpha = 0.30f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = accent,
                    modifier = Modifier.size(21.dp)
                )
            }
            Spacer(Modifier.height(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun SubjectDashboardCard(
    subject: Subject,
    topicProgressMap: Map<String, TopicProgress>,
    onClick: () -> Unit
) {
    val accent = subjectAccentColor(subject.code)
    val completedCount = subject.units.sumOf { unit ->
        unit.topics.count { topic -> topicProgressMap[topic.id]?.completed == true }
    }
    val totalCount = subject.totalTopics
    val progress = if (totalCount > 0) completedCount.toFloat() / totalCount else 0f

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("subject_card_${subject.code}")
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.outline.copy(alpha = 0.65f)
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SubjectIconBadge(subjectCode = subject.code, sizeDp = 48)
                Spacer(Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            color = accent.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = subject.code,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = accent,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                        Text(
                            text = "${subject.units.size} Units • ${subject.highYieldCount} High-Yield",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = subject.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = subject.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = "Open ${subject.title}",
                    tint = accent,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CosmicProgressBar(
                    progress = progress,
                    accentColor = accent,
                    secondaryColor = PharmaTealBright,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "$completedCount/$totalCount",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
