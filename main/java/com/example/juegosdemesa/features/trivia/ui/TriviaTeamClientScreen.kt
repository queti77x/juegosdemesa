package com.example.juegosdemesa.features.trivia.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.juegosdemesa.features.trivia.viewmodel.TriviaTeamClientViewModel

@Composable
fun TriviaTeamClientScreen(
    viewModel: TriviaTeamClientViewModel,
    onExit: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(state.teamName, style = MaterialTheme.typography.headlineMedium)

            when {
                state.failedToConnect -> ConnectionErrorState(onExit = onExit)
                state.waitingForHost -> WaitingForHostState()
                state.canBuzz -> BuzzReadyState(onBuzz = viewModel::sendBuzz)
                state.awaitingQuestion -> AwaitingQuestionState()
                state.canAnswer -> AnswerOptionsState(
                    question = state.currentQuestion,
                    answers = state.currentAnswers,
                    eliminatedAnswers = state.eliminatedAnswers,
                    onAnswer = viewModel::sendAnswer
                )
                else -> IdleState()
            }

            Spacer(modifier = Modifier.weight(1f))

            // 🔹 Botón para volver al lobby
            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = onExit,
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Text("Salir", color = MaterialTheme.colorScheme.onSecondaryContainer)
            }
        }
    }
}

@Composable
private fun WaitingForHostState() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        CircularProgressIndicator()
        Text("Conectado. Esperando a que el líder inicie la partida...")
    }
}

@Composable
private fun BuzzReadyState(onBuzz: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text("¡Sé el primero en pulsar!", style = MaterialTheme.typography.titleLarge)
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = onBuzz
        ) {
            Text("¡Responder!", style = MaterialTheme.typography.headlineSmall)
        }
    }
}

@Composable
private fun AwaitingQuestionState() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        CircularProgressIndicator()
        Text("Esperando pregunta...", style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
private fun AnswerOptionsState(
    question: String,
    answers: List<String>,
    eliminatedAnswers: Set<Int>,
    onAnswer: (Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(question, style = MaterialTheme.typography.titleMedium)
            }
        }

        answers.forEachIndexed { index, answer ->
            val enabled = index !in eliminatedAnswers
            Button(
                modifier = Modifier.fillMaxWidth(),
                enabled = enabled,
                onClick = { onAnswer(index) }
            ) {
                Text(answer, style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

@Composable
private fun IdleState() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Esperando instrucciones...", style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            "Mantén la app abierta; el anfitrión enviará la próxima acción.",
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Composable
private fun ConnectionErrorState(onExit: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Error de conexión con el líder.")
        Button(onClick = onExit) {
            Text("Volver")
        }
    }
}
