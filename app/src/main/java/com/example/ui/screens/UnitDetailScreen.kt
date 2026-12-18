package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.RguhsContentProvider
import com.example.model.ExamQuestion
import com.example.model.McqQuestion
import com.example.model.ShortNote
import com.example.model.StudyTopic
import com.example.model.TopicPriority
import com.example.model.TopicProgress
import com.example.ui.components.CosmicStarfieldCanvas
import com.example.ui.components.PriorityBadge
import com.example.ui.components.subjectAccentColor
import com.example.ui.theme.CosmicMidnight
import com.example.ui.theme.CosmicNavy
import com.example.ui.theme.ElectricIndigo
import com.example.ui.theme.PharmaTeal
import com.example.ui.theme.PharmaTealBright
import com.example.ui.theme.StarlightGoldBright
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UnitDetailScreen(
    subjectCode: String,
    unitNumber: Int,
    topicProgressMap: Map<String, TopicProgress>,
    onBack: () -> Unit,
    onOpenTopic: (String) -> Unit,
    onStartUnitTest: () -> Unit
) {
    val unit = RguhsContentProvider.getUnit(subjectCode, unitNumber)
    if (unit == null) {
        onBack()
        return
    }
    val accent = subjectAccentColor(subjectCode)
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    val sectionLabels = listOf(
        "1. Syllabus",
        "2. Most Important",
        "3. Frequently Asked",
        "4. 10-Mark Qs",
        "5. 5-Mark Qs",
        "6. 2-Mark Qs",
        "7. Short Notes",
        "8. MCQs",
        "9. Quick Revision",
        "10. Unit Test"
    )
    // Exact LazyColumn item indices for each of the 10 ordered sections
    val sectionAnchorIndices = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
    var selectedChip by remember { mutableIntStateOf(0) }

    val mostImportantTopics = unit.topics.filter {
        it.priority == TopicPriority.VERY_IMPORTANT || it.priority == TopicPriority.IMPORTANT
    }
    val frequentlyAskedTopics = unit.topics.sortedBy { it.priority.ordinal }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "$subjectCode • UNIT $unitNumber",
                            style = MaterialTheme.typography.labelMedium,
                            color = accent
                        )
                        Text(
                            text = unit.title,
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("unit_back_button")) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Quick-Jump Bar reflecting the strict 10-step Unit-Wise Learning Order
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                itemsIndexed(sectionLabels) { idx, label ->
                    FilterChip(
                        selected = selectedChip == idx,
                        onClick = {
                            selectedChip = idx
                            coroutineScope.launch {
                                listState.animateScrollToItem(sectionAnchorIndices[idx])
                            }
                        },
                        label = { Text(label, style = MaterialTheme.typography.labelSmall) }
                    )
                }
            }

            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Index 0: Unit Overview Banner
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                        border = BorderStroke(1.dp, accent.copy(alpha = 0.25f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = "PCI Syllabus Scope (${unit.hoursAllotted} Teaching Hours)",
                                style = MaterialTheme.typography.labelMedium,
                                color = accent
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = unit.syllabusSummary,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Index 1: 1. Complete Syllabus Topics
                item {
                    UnitSectionBlock(
                        number = "1",
                        title = "Complete Syllabus Topics",
                        subtitle = "Tap any topic to open its dedicated study page"
                    ) {
                        unit.topics.forEach { topic ->
                            TopicListItemCard(
                                topic = topic,
                                isCompleted = topicProgressMap[topic.id]?.completed == true,
                                onClick = { onOpenTopic(topic.id) }
                            )
                        }
                    }
                }

                // Index 2: 2. Most Important Topics
                item {
                    UnitSectionBlock(
                        number = "2",
                        title = "Most Important Topics",
                        subtitle = "Priority exam preparation (Very Important & Important)"
                    ) {
                        mostImportantTopics.forEach { topic ->
                            TopicListItemCard(
                                topic = topic,
                                isCompleted = topicProgressMap[topic.id]?.completed == true,
                                onClick = { onOpenTopic(topic.id) }
                            )
                        }
                    }
                }

                // Index 3: 3. Frequently Asked University Exam Topics
                item {
                    UnitSectionBlock(
                        number = "3",
                        title = "Frequently Asked RGUHS Exam Topics",
                        subtitle = "Ordered by verified past-paper appearance frequency"
                    ) {
                        frequentlyAskedTopics.forEach { topic ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onOpenTopic(topic.id) },
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = topic.rguhsFrequency,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = StarlightGoldBright
                                        )
                                        Spacer(Modifier.height(2.dp))
                                        Text(
                                            text = topic.title,
                                            style = MaterialTheme.typography.titleSmall
                                        )
                                    }
                                    Spacer(Modifier.width(8.dp))
                                    PriorityBadge(priority = topic.priority, compact = true)
                                }
                            }
                        }
                    }
                }

                // Index 4: 4. Important 10-Mark Questions
                item {
                    UnitSectionBlock(
                        number = "4",
                        title = "Important 10-Mark Questions",
                        subtitle = "Long Essays • Tap to view answer outline"
                    ) {
                        unit.tenMarkQuestions.forEach { q ->
                            ExpandableExamQuestionCard(q)
                        }
                    }
                }

                // Index 5: 5. Important 5-Mark Questions
                item {
                    UnitSectionBlock(
                        number = "5",
                        title = "Important 5-Mark Questions",
                        subtitle = "Short Essays • Tap to view answer outline"
                    ) {
                        unit.fiveMarkQuestions.forEach { q ->
                            ExpandableExamQuestionCard(q)
                        }
                    }
                }

                // Index 6: 6. Important 2-Mark Questions
                item {
                    UnitSectionBlock(
                        number = "6",
                        title = "Important 2-Mark Questions",
                        subtitle = "Short Answers • Crisp scoring definitions"
                    ) {
                        unit.twoMarkQuestions.forEach { q ->
                            ExpandableExamQuestionCard(q)
                        }
                    }
                }

                // Index 7: 7. Short Notes
                item {
                    UnitSectionBlock(
                        number = "7",
                        title = "Short Notes",
                        subtitle = "Structured high-yield exam summaries"
                    ) {
                        unit.shortNotes.forEach { note ->
                            ShortNoteCard(note)
                        }
                    }
                }

                // Index 8: 8. MCQs
                item {
                    UnitSectionBlock(
                        number = "8",
                        title = "MCQs Practice",
                        subtitle = "Tap an option for instant explanation"
                    ) {
                        UnitMcqPracticeList(unit.mcqs)
                    }
                }

                // Index 9: 9. Quick Revision Notes
                item {
                    UnitSectionBlock(
                        number = "9",
                        title = "Quick Revision Notes",
                        subtitle = "Last-minute rapid recall checkpoints"
                    ) {
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            ),
                            border = BorderStroke(1.dp, PharmaTeal.copy(alpha = 0.35f))
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                unit.quickRevisionNotes.forEach { point ->
                                    Row(verticalAlignment = Alignment.Top) {
                                        Icon(
                                            imageVector = Icons.Rounded.AutoAwesome,
                                            contentDescription = null,
                                            tint = StarlightGoldBright,
                                            modifier = Modifier
                                                .padding(top = 3.dp)
                                                .size(15.dp)
                                        )
                                        Spacer(Modifier.width(8.dp))
                                        Text(
                                            text = point,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Index 10: 10. Unit Test
                item {
                    UnitSectionBlock(
                        number = "10",
                        title = "Unit Test",
                        subtitle = "Evaluate your mastery & save score to profile"
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(20.dp))
                                .background(
                                    Brush.linearGradient(
                                        listOf(CosmicMidnight, CosmicNavy, ElectricIndigo.copy(alpha = 0.7f))
                                    )
                                )
                        ) {
                            CosmicStarfieldCanvas(
                                modifier = Modifier.matchParentSize(),
                                showOrbits = false
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Unit $unitNumber Mastery Quiz",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = Color.White
                                    )
                                    Text(
                                        text = "${unit.mcqs.size} Exam MCQs • Timed & Graded",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.White.copy(alpha = 0.8f)
                                    )
                                }
                                Button(
                                    onClick = onStartUnitTest,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = PharmaTealBright,
                                        contentColor = CosmicMidnight
                                    ),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.testTag("start_unit_test_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Quiz,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text("Start Test", style = MaterialTheme.typography.labelLarge)
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(24.dp))
                }
            }
        }
    }
}

@Composable
private fun UnitSectionBlock(
    number: String,
    title: String,
    subtitle: String,
    content: @Composable () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(ElectricIndigo),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = number,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.White
                )
            }
            Spacer(Modifier.width(10.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        content()
    }
}

@Composable
private fun TopicListItemCard(
    topic: StudyTopic,
    isCompleted: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("topic_card_${topic.id}")
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            1.dp,
            if (isCompleted) PharmaTeal.copy(alpha = 0.5f)
            else MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)
        )
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (isCompleted) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                contentDescription = if (isCompleted) "Completed" else "Pending",
                tint = if (isCompleted) PharmaTeal else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(22.dp)
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                PriorityBadge(priority = topic.priority)
                Text(
                    text = topic.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = topic.rguhsFrequency,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(Modifier.width(8.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = "Open topic",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
fun ExpandableExamQuestionCard(question: ExamQuestion) {
    var expanded by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = ElectricIndigo.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = "${question.marks} MARKS",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = ElectricIndigo,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    PriorityBadge(priority = question.priority, compact = true)
                }
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = question.question,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = question.rguhsYears,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            AnimatedVisibility(visible = expanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f))
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "RGUHS Scoring Outline:",
                        style = MaterialTheme.typography.labelMedium,
                        color = PharmaTeal
                    )
                    question.answerOutline.forEach { step ->
                        Text(
                            text = "• $step",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ShortNoteCard(note: ShortNote) {
    var expanded by remember { mutableStateOf(true) }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = note.title,
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.weight(1f)
                )
                PriorityBadge(priority = note.priority, compact = true)
            }
            Text(
                text = note.rguhsYears,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            AnimatedVisibility(visible = expanded) {
                Column(
                    modifier = Modifier.padding(top = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    note.points.forEach { pt ->
                        Text(
                            text = "• $pt",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun UnitMcqPracticeList(mcqs: List<McqQuestion>) {
    val selectedAnswers = remember { mutableStateMapOf<String, Int>() }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        mcqs.forEachIndexed { idx, mcq ->
            val picked = selectedAnswers[mcq.id]
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Q${idx + 1}. ${mcq.question}",
                        style = MaterialTheme.typography.titleSmall
                    )
                    mcq.options.forEachIndexed { optIdx, optText ->
                        val isPicked = picked == optIdx
                        val isCorrect = optIdx == mcq.correctIndex
                        val bg = when {
                            picked == null -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            isCorrect -> PharmaTeal.copy(alpha = 0.18f)
                            isPicked && !isCorrect -> Color(0xFFDC2626).copy(alpha = 0.16f)
                            else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                        }
                        val border = when {
                            picked == null -> MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                            isCorrect -> PharmaTeal
                            isPicked && !isCorrect -> Color(0xFFDC2626)
                            else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(bg)
                                .border(1.dp, border, RoundedCornerShape(12.dp))
                                .clickable { selectedAnswers[mcq.id] = optIdx }
                                .padding(horizontal = 12.dp, vertical = 10.dp)
                        ) {
                            Text(
                                text = "${('A' + optIdx)}. $optText",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                    if (picked != null) {
                        Text(
                            text = "Explanation: ${mcq.explanation}",
                            style = MaterialTheme.typography.bodySmall,
                            color = PharmaTeal
                        )
                    }
                }
            }
        }
    }
}
