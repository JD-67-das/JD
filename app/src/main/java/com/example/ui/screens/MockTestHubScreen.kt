package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.RguhsContentProvider
import com.example.model.TestAttempt
import com.example.ui.components.CosmicStarfieldCanvas
import com.example.ui.components.SectionHeaderWithStar
import com.example.ui.components.SubjectIconBadge
import com.example.ui.components.subjectAccentColor
import com.example.ui.theme.CosmicMidnight
import com.example.ui.theme.CosmicNavy
import com.example.ui.theme.PharmaTeal
import com.example.ui.theme.PharmaTealBright
import com.example.ui.theme.StarlightGoldBright
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MockTestHubScreen(
    testAttempts: List<TestAttempt>,
    showBackButton: Boolean = false,
    onBack: () -> Unit = {},
    onStartMockTest: (subjectCode: String) -> Unit,
    bottomBarPadding: PaddingValues = PaddingValues()
) {
    val subjects = RguhsContentProvider.subjects

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Mock Test Hub", style = MaterialTheme.typography.titleLarge)
                        Text(
                            text = "Timed RGUHS MCQ Practice & Analytics",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    if (showBackButton) {
                        IconButton(onClick = onBack, modifier = Modifier.testTag("mock_back_button")) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = innerPadding.calculateTopPadding() + 8.dp,
                bottom = bottomBarPadding.calculateBottomPadding() + innerPadding.calculateBottomPadding() + 24.dp
            ),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .background(Brush.linearGradient(listOf(CosmicMidnight, CosmicNavy)))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_exam_prep),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        alpha = 0.45f,
                        modifier = Modifier.matchParentSize()
                    )
                    CosmicStarfieldCanvas(modifier = Modifier.matchParentSize(), showOrbits = true)
                    Column(modifier = Modifier.padding(20.dp)) {
                        Surface(
                            color = StarlightGoldBright.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoAwesome,
                                    contentDescription = null,
                                    tint = StarlightGoldBright,
                                    modifier = Modifier.size(13.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    text = "GRAND SEM-5 MOCK",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = StarlightGoldBright
                                )
                            }
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = "All-Subjects RGUHS Rapid Test",
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White
                        )
                        Text(
                            text = "15 mixed questions across BP501T–BP505T with instant explanations.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.82f)
                        )
                        Spacer(Modifier.height(14.dp))
                        Button(
                            onClick = { onStartMockTest("ALL") },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = PharmaTealBright,
                                contentColor = CosmicMidnight
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.testTag("grand_mock_start_button")
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("Start Grand Mock Test")
                        }
                    }
                }
            }

            item {
                SectionHeaderWithStar(
                    title = "Subject-Wise Mock Tests",
                    subtitle = "All 5 units combined per subject"
                )
            }

            items(subjects, key = { it.code }) { subject ->
                val mcqCount = subject.units.sumOf { it.mcqs.size }
                val accent = subjectAccentColor(subject.code)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("mock_subject_${subject.code}")
                        .clickable { onStartMockTest(subject.code) },
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SubjectIconBadge(subjectCode = subject.code, sizeDp = 44)
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${subject.code} • ${subject.shortTitle}",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "$mcqCount Exam MCQs • All 5 Units",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Surface(
                            color = accent.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = "Attempt",
                                style = MaterialTheme.typography.labelMedium,
                                color = accent,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                            )
                        }
                    }
                }
            }

            item {
                SectionHeaderWithStar(
                    title = "Recent Test History",
                    subtitle = "Saved scores synced to your cloud account"
                )
            }

            if (testAttempts.isEmpty()) {
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.EmojiEvents,
                                contentDescription = null,
                                tint = StarlightGoldBright,
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(Modifier.height(6.dp))
                            Text("No tests attempted yet", style = MaterialTheme.typography.titleSmall)
                            Text(
                                text = "Complete any unit quiz or subject mock test to track your accuracy.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(testAttempts.take(10), key = { it.id.ifBlank { "${it.testTitle}_${it.timeSpentSeconds}" } }) { attempt ->
                    val pct = ((attempt.score.toFloat() / attempt.totalQuestions.coerceAtLeast(1)) * 100).roundToInt()
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = attempt.testTitle,
                                    style = MaterialTheme.typography.titleSmall
                                )
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "${attempt.subjectCode} • ${attempt.testType}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Icon(
                                        imageVector = Icons.Rounded.Timer,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(13.dp)
                                    )
                                    Text(
                                        text = "${attempt.timeSpentSeconds}s",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Surface(
                                color = (if (pct >= 70) PharmaTeal else StarlightGoldBright).copy(alpha = 0.16f),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text(
                                    text = "${attempt.score}/${attempt.totalQuestions} ($pct%)",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (pct >= 70) PharmaTeal else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
