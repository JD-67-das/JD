package com.example.ui.screens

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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.RguhsContentProvider
import com.example.ui.components.CosmicProgressBar
import com.example.ui.components.CosmicStarfieldCanvas
import com.example.ui.theme.CosmicMidnight
import com.example.ui.theme.CosmicNavy
import com.example.ui.theme.ElectricIndigo
import com.example.ui.theme.PharmaTeal
import com.example.ui.theme.PharmaTealBright
import com.example.ui.theme.StarlightGoldBright
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizRunnerScreen(
    subjectCode: String,
    unitNumber: Int, // 0 = full subject or ALL mock test
    onBack: () -> Unit,
    onQuizSubmitted: (
        testTitle: String,
        testType: String,
        subjectCode: String,
        unitNumber: Int,
        score: Int,
        totalQuestions: Int,
        timeSpentSeconds: Int
    ) -> Unit
) {
    val questions = remember(subjectCode, unitNumber) {
        if (unitNumber > 0) {
            RguhsContentProvider.getUnit(subjectCode, unitNumber)?.mcqs ?: emptyList()
        } else {
            RguhsContentProvider.getMcqsForSubject(subjectCode)
        }
    }

    val testTitle = remember(subjectCode, unitNumber) {
        when {
            unitNumber > 0 -> "$subjectCode Unit $unitNumber Test"
            subjectCode == "ALL" -> "Sem 5 Grand Mock Test"
            else -> "$subjectCode Full Subject Mock"
        }
    }
    val testType = if (unitNumber > 0) "UNIT_TEST" else "MOCK_TEST"

    var currentIndex by remember { mutableIntStateOf(0) }
    val answers = remember { mutableStateMapOf<Int, Int>() }
    var elapsedSeconds by remember { mutableIntStateOf(0) }
    var submitted by remember { mutableStateOf(false) }

    LaunchedEffect(submitted) {
        while (!submitted) {
            delay(1000L)
            elapsedSeconds++
        }
    }

    if (questions.isEmpty()) {
        onBack()
        return
    }

    val currentQ = questions[currentIndex]
    val answeredCount = answers.size
    val score = remember(submitted) {
        questions.indices.count { i -> answers[i] == questions[i].correctIndex }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(testTitle, style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = if (submitted) "Completed in ${elapsedSeconds}s"
                            else "Question ${currentIndex + 1} of ${questions.size}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("quiz_back_button")) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.padding(end = 12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Timer,
                                contentDescription = null,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = String.format("%02d:%02d", elapsedSeconds / 60, elapsedSeconds % 60),
                                style = MaterialTheme.typography.labelMedium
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
        if (!submitted) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    CosmicProgressBar(
                        progress = (currentIndex + 1).toFloat() / questions.size,
                        accentColor = ElectricIndigo,
                        secondaryColor = PharmaTealBright
                    )

                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "${currentQ.subjectCode} • Unit ${currentQ.unitNumber}",
                                style = MaterialTheme.typography.labelMedium,
                                color = ElectricIndigo
                            )
                            Text(
                                text = currentQ.question,
                                style = MaterialTheme.typography.titleMedium
                            )

                            currentQ.options.forEachIndexed { optIdx, option ->
                                val isSelected = answers[currentIndex] == optIdx
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(
                                            if (isSelected) ElectricIndigo.copy(alpha = 0.14f)
                                            else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                                        )
                                        .border(
                                            1.5.dp,
                                            if (isSelected) ElectricIndigo else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
                                            RoundedCornerShape(14.dp)
                                        )
                                        .clickable { answers[currentIndex] = optIdx }
                                        .padding(14.dp)
                                ) {
                                    Text(
                                        text = "${('A' + optIdx)}. $option",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "$answeredCount of ${questions.size} answered",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (currentIndex > 0) {
                            OutlinedButton(
                                onClick = { currentIndex-- },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text("Previous")
                            }
                        }
                        if (currentIndex < questions.lastIndex) {
                            Button(
                                onClick = { currentIndex++ },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text("Next Question")
                            }
                        } else {
                            Button(
                                onClick = {
                                    submitted = true
                                    val finalScore = questions.indices.count { i ->
                                        answers[i] == questions[i].correctIndex
                                    }
                                    onQuizSubmitted(
                                        testTitle,
                                        testType,
                                        subjectCode,
                                        unitNumber,
                                        finalScore,
                                        questions.size,
                                        elapsedSeconds
                                    )
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = PharmaTeal),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("submit_quiz_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = null)
                                Spacer(Modifier.width(6.dp))
                                Text("Submit Test")
                            }
                        }
                    }
                }
            }
        } else {
            val pct = ((score.toFloat() / questions.size) * 100).roundToInt()
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(22.dp))
                            .background(Brush.linearGradient(listOf(CosmicMidnight, CosmicNavy)))
                    ) {
                        CosmicStarfieldCanvas(modifier = Modifier.matchParentSize(), showOrbits = true)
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
                                modifier = Modifier.size(44.dp)
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = "$score / ${questions.size} ($pct%)",
                                style = MaterialTheme.typography.displaySmall,
                                color = Color.White
                            )
                            Text(
                                text = if (pct >= 70) "Stellar Pharmacy Mastery!" else "Keep revising & try again!",
                                style = MaterialTheme.typography.titleSmall,
                                color = PharmaTealBright
                            )
                            Spacer(Modifier.height(14.dp))
                            Button(
                                onClick = onBack,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = PharmaTealBright,
                                    contentColor = CosmicMidnight
                                )
                            ) {
                                Text("Done & Return")
                            }
                        }
                    }
                }

                itemsIndexed(questions) { idx, q ->
                    val picked = answers[idx]
                    val isRight = picked == q.correctIndex
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(
                            1.dp,
                            if (isRight) PharmaTeal.copy(alpha = 0.5f) else Color(0xFFDC2626).copy(alpha = 0.5f)
                        )
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "Q${idx + 1}. ${q.question}",
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = "Your Answer: ${picked?.let { q.options[it] } ?: "Skipped"}",
                                style = MaterialTheme.typography.bodySmall,
                                color = if (isRight) PharmaTeal else Color(0xFFDC2626)
                            )
                            Text(
                                text = "Correct Answer: ${q.options[q.correctIndex]}",
                                style = MaterialTheme.typography.bodySmall,
                                color = PharmaTeal
                            )
                            Text(
                                text = q.explanation,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}
