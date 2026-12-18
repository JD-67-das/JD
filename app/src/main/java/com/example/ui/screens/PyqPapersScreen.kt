package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.RguhsContentProvider
import com.example.ui.components.SectionHeaderWithStar
import com.example.ui.components.subjectAccentColor
import com.example.ui.theme.ElectricIndigo
import com.example.ui.theme.PharmaTeal
import com.example.ui.theme.StarlightGold

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PyqPapersScreen(
    showBackButton: Boolean = false,
    onBack: () -> Unit = {},
    bottomBarPadding: PaddingValues = PaddingValues()
) {
    val papers = RguhsContentProvider.previousYearPapers
    var selectedCode by remember { mutableStateOf(papers.first().subjectCode) }
    val paper = papers.find { it.subjectCode == selectedCode } ?: papers.first()
    val accent = subjectAccentColor(paper.subjectCode)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("RGUHS Question Papers", style = MaterialTheme.typography.titleLarge)
                        Text(
                            text = "Official 75-Mark Old PCI Pattern",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    if (showBackButton) {
                        IconButton(onClick = onBack, modifier = Modifier.testTag("pyq_back_button")) {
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(top = innerPadding.calculateTopPadding())
        ) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(papers, key = { it.id }) { p ->
                    FilterChip(
                        selected = selectedCode == p.subjectCode,
                        onClick = { selectedCode = p.subjectCode },
                        label = { Text(p.subjectCode) }
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 8.dp,
                    bottom = bottomBarPadding.calculateBottomPadding() + innerPadding.calculateBottomPadding() + 20.dp
                ),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, accent.copy(alpha = 0.4f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = accent.copy(alpha = 0.14f),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = paper.subjectCode,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = accent,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                                Text(
                                    text = "${paper.totalMarks} Marks • ${paper.duration}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = paper.subjectTitle,
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text(
                                text = paper.examSession,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                item {
                    PyqSectionCard(
                        title = "Part A: Long Essays (2 × 10 = 20 Marks)",
                        subtitle = "Answer any TWO questions",
                        accentColor = ColorBadgeType.TEN,
                        questions = paper.longEssays
                    )
                }

                item {
                    PyqSectionCard(
                        title = "Part B: Short Essays (7 × 5 = 35 Marks)",
                        subtitle = "Answer any SEVEN questions",
                        accentColor = ColorBadgeType.FIVE,
                        questions = paper.shortEssays
                    )
                }

                item {
                    PyqSectionCard(
                        title = "Part C: Short Answers (10 × 2 = 20 Marks)",
                        subtitle = "Answer ALL ten questions",
                        accentColor = ColorBadgeType.TWO,
                        questions = paper.shortAnswers
                    )
                }
            }
        }
    }
}

private enum class ColorBadgeType { TEN, FIVE, TWO }

@Composable
private fun PyqSectionCard(
    title: String,
    subtitle: String,
    accentColor: ColorBadgeType,
    questions: List<String>
) {
    val badgeColor = when (accentColor) {
        ColorBadgeType.TEN -> ElectricIndigo
        ColorBadgeType.FIVE -> StarlightGold
        ColorBadgeType.TWO -> PharmaTeal
    }
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            SectionHeaderWithStar(title = title, subtitle = subtitle)
            questions.forEach { qText ->
                Surface(
                    color = badgeColor.copy(alpha = 0.06f),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(0.75.dp, badgeColor.copy(alpha = 0.2f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = qText,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }
    }
}
