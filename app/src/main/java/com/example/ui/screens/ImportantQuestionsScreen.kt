package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.RguhsContentProvider
import com.example.model.TopicPriority
import com.example.ui.components.SectionHeaderWithStar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImportantQuestionsScreen(
    showBackButton: Boolean = false,
    onBack: () -> Unit = {},
    bottomBarPadding: PaddingValues = PaddingValues()
) {
    val subjectOptions = listOf("ALL", "BP501T", "BP502T", "BP503T", "BP504T", "BP505T")
    val markOptions = listOf(0, 10, 5, 2)
    val priorityOptions: List<TopicPriority?> = listOf(
        null,
        TopicPriority.VERY_IMPORTANT,
        TopicPriority.IMPORTANT,
        TopicPriority.MODERATE
    )

    var selectedSubject by remember { mutableStateOf("ALL") }
    var selectedMarks by remember { mutableIntStateOf(0) }
    var selectedPriority by remember { mutableStateOf<TopicPriority?>(null) }

    val filteredQuestions = remember(selectedSubject, selectedMarks, selectedPriority) {
        RguhsContentProvider.allQuestions.filter { q ->
            (selectedSubject == "ALL" || q.subjectCode == selectedSubject) &&
                (selectedMarks == 0 || q.marks == selectedMarks) &&
                (selectedPriority == null || q.priority == selectedPriority)
        }.sortedBy { it.priority.ordinal }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Important Questions", style = MaterialTheme.typography.titleLarge)
                        Text(
                            text = "RGUHS Verified Question Bank (${filteredQuestions.size})",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    if (showBackButton) {
                        IconButton(onClick = onBack, modifier = Modifier.testTag("iq_back_button")) {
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
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(subjectOptions) { code ->
                    FilterChip(
                        selected = selectedSubject == code,
                        onClick = { selectedSubject = code },
                        label = { Text(if (code == "ALL") "All Subjects" else code) }
                    )
                }
            }

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(markOptions) { m ->
                    FilterChip(
                        selected = selectedMarks == m,
                        onClick = { selectedMarks = m },
                        label = { Text(if (m == 0) "All Marks" else "$m-Mark") }
                    )
                }
                items(priorityOptions) { pri ->
                    FilterChip(
                        selected = selectedPriority == pri,
                        onClick = { selectedPriority = pri },
                        label = { Text(pri?.label ?: "All Priorities") }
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
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    SectionHeaderWithStar(
                        title = "${filteredQuestions.size} Exam Questions",
                        subtitle = "Tap any question card to expand the RGUHS answer outline"
                    )
                }
                items(filteredQuestions, key = { it.id }) { q ->
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "${q.subjectCode} • Unit ${q.unitNumber}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(start = 4.dp)
                        )
                        ExpandableExamQuestionCard(q)
                    }
                }
            }
        }
    }
}
