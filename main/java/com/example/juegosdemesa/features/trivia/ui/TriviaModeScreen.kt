package com.example.juegosdemesa.features.trivia.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.juegosdemesa.features.trivia.model.TriviaQuestion
import com.example.juegosdemesa.features.trivia.viewmodel.TriviaUiState
import com.example.juegosdemesa.features.trivia.viewmodel.TriviaViewModel
import com.example.juegosdemesa.ui.theme.GameMasterTheme

@Composable
fun TriviaModeScreen(
    onBack: () -> Unit,
    viewModel: TriviaViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()

    Surface(modifier = modifier.fillMaxSize()) {
        when {
            state.gameFinished -> TriviaResultScreen(
                score = state.score,
                totalQuestions = state.totalQuestions,
                onRestart = { viewModel.restartGame() },
                onExit = onBack
            )

            state.currentQuestion != null -> TriviaQuestionScreen(
                state = state,
                onSelectAnswer = { viewModel.submitAnswer(it) },
                onNext = { viewModel.goToNextQuestion() },
                onBack = onBack
            )

            else -> Text("Cargando preguntas...", modifier = Modifier.padding(24.dp))
        }
    }
}

@Composable
private fun TriviaQuestionScreen(
    state: TriviaUiState,
    onSelectAnswer: (Int) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    val question = state.currentQuestion!!

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Trivia por equipos",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "Pregunta ${state.currentIndex + 1} de ${state.totalQuestions}",
            style = MaterialTheme.typography.bodyMedium
        )
        Divider()

        QuestionCard(question = question)

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f, fill = false)
        ) {
            itemsIndexed(question.answers) { index, answer ->
                AnswerOption(
                    text = answer,
                    index = index,
                    isSelected = state.selectedAnswerIndex == index,
                    isCorrect = if (state.isAnswerSelected) question.correctIndex == index else null,
                    onClick = {
                        if (!state.isAnswerSelected) onSelectAnswer(index)
                    }
                )
            }
        }

        if (state.isAnswerSelected) {
            val message = if (state.isAnswerCorrect == true) {
                "¡Respuesta correcta!"
            } else {
                "Ups, la respuesta correcta era: ${question.answers[question.correctIndex]}"
            }
            Text(text = message, style = MaterialTheme.typography.bodyLarge)
            Button(onClick = onNext) { Text("Siguiente") }
        } else {
            Button(onClick = onBack) { Text("Volver al lobby") }
        }
    }
}

@Composable
private fun QuestionCard(question: TriviaQuestion) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        modifier = Modifier.fillMaxSize(fraction = 0.4f)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = question.category.uppercase(),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = question.question,
                style = MaterialTheme.typography.titleLarge
            )
        }
    }
}

@Composable
private fun AnswerOption(
    text: String,
    index: Int,
    isSelected: Boolean,
    isCorrect: Boolean?,
    onClick: () -> Unit
) {
    val containerColor: Color
    val textColor: Color

    if (isCorrect == null) {
        containerColor = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface
        textColor = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
    } else {
        containerColor = when {
            isCorrect -> Color(0xFF4CAF50)
            isSelected && !isCorrect -> Color(0xFFE57373)
            else -> MaterialTheme.colorScheme.surface
        }
        textColor = MaterialTheme.colorScheme.onPrimary
    }

    Card(
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodyLarge,
            color = textColor
        )
    }
}

@Composable
private fun TriviaResultScreen(
    score: Int,
    totalQuestions: Int,
    onRestart: () -> Unit,
    onExit: () -> Unit
) {
    AlertDialog(
        onDismissRequest = { },
        title = { Text("¡Trivia completada!") },
        text = {
            Text("Puntuación: $score / $totalQuestions.¿Jugamos otra ronda o volvemos al lobby?")
        },
        confirmButton = {
            Button(onClick = onRestart) { Text("Jugar de nuevo") }
        },
        dismissButton = {
            Button(onClick = onExit) { Text("Volver al lobby") }
        }
    )
}

@Preview(showBackground = true)
@Composable
private fun TriviaQuestionScreenPreview() {
    val demoState = TriviaUiState(
        currentQuestion = TriviaQuestion(
            id = "1",
            category = "Ciencia",
            question = "¿Qué planeta es conocido como el planeta rojo?",
            answers = listOf("Venus", "Marte", "Júpiter", "Mercurio"),
            correctIndex = 1
        ),
        totalQuestions = 3
    )
    GameMasterTheme {
        TriviaQuestionScreen(
            state = demoState,
            onSelectAnswer = {},
            onNext = {},
            onBack = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun TriviaResultScreenPreview() {
    GameMasterTheme {
        TriviaResultScreen(
            score = 2,
            totalQuestions = 3,
            onRestart = {},
            onExit = {}
        )
    }
}