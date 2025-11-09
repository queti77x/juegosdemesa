package com.example.juegosdemesa.features.trivia.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.juegosdemesa.features.trivia.viewmodel.TriviaGameUiState
import com.example.juegosdemesa.features.trivia.viewmodel.TriviaGameViewModel
import kotlinx.coroutines.flow.collectLatest

@Composable
fun TriviaHostScreen(
    viewModel: TriviaGameViewModel,
    onExit: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    val contextMsg = remember { mutableStateOf("Esperando equipos...") }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            HostHeader(state = state, onExit = onExit)
            Divider()

            // 🔹 Panel de equipos conectados
            ConnectedTeamsPanel(viewModel = viewModel, contextMsg = contextMsg)

            Divider()

            when {
                state.gameFinished -> FinishedSection(
                    state = state,
                    onPlayAgain = { viewModel.restartGame() }
                )
                else -> ActiveHostSection(
                    state = state,
                    viewModel = viewModel,
                    contextMsg = contextMsg
                )
            }
        }
    }
}

@Composable
private fun HostHeader(state: TriviaGameUiState, onExit: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text("Trivia GameMaster", style = MaterialTheme.typography.headlineSmall)
            Text(
                state.phase.name,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
        Button(onClick = onExit) { Text("Salir al lobby") }
    }
}

@Composable
private fun ConnectedTeamsPanel(
    viewModel: TriviaGameViewModel,
    contextMsg: MutableState<String>
) {
    val connectedEndpoints by viewModel.connectedTeams.collectAsState()

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Equipos conectados", style = MaterialTheme.typography.titleMedium)
        Text(
            if (connectedEndpoints.isEmpty()) "Esperando equipos..."
            else "${connectedEndpoints.size} equipo(s) conectado(s)",
            style = MaterialTheme.typography.bodySmall
        )
        Spacer(modifier = Modifier.height(4.dp))
        Divider()
    }

    // 🔹 Mantén sincronizado el mensaje contextual
    LaunchedEffect(connectedEndpoints) {
        contextMsg.value = if (connectedEndpoints.isEmpty()) {
            "Esperando equipos..."
        } else {
            "${connectedEndpoints.size} equipo(s) conectado(s)"
        }
    }
}

@Composable
private fun ActiveHostSection(
    state: TriviaGameUiState,
    viewModel: TriviaGameViewModel,
    contextMsg: MutableState<String>
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        QuestionCardHost(state = state)
        BuzzStatus(state = state)
        TeamStandings(state = state)

        // 🔹 Enviar pregunta manualmente (para test o sincronización)
        if (state.currentQuestion != null && !state.awaitingNextQuestion) {
            Button(
                modifier = Modifier.align(Alignment.End),
                onClick = {
                    val q = state.currentQuestion!!
                    val msg = "QUESTION:${q.question}|${q.answers.joinToString(";")}"
                    viewModel.sendMessageToClients(msg)
                    contextMsg.value = "Pregunta enviada a equipos"
                }
            ) { Text("Enviar pregunta a equipos") }
        }

        // 🔹 Avanzar a la siguiente pregunta
        if (state.awaitingNextQuestion) {
            Button(
                modifier = Modifier.align(Alignment.End),
                onClick = { viewModel.startNextQuestion(true) }
            ) { Text("Siguiente pregunta") }
        }
    }
}

@Composable
private fun QuestionCardHost(state: TriviaGameUiState) {
    val question = state.currentQuestion ?: return
    OutlinedCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "Pregunta ${state.currentQuestionIndex + 1} de ${state.totalQuestions}",
                style = MaterialTheme.typography.labelLarge
            )
            Text(question.question, style = MaterialTheme.typography.titleLarge)
            Text("Categoría: ${question.category}", style = MaterialTheme.typography.bodyMedium)

            if (state.showHint && !question.hint.isNullOrBlank()) {
                Divider()
                Text("Pista:", style = MaterialTheme.typography.titleSmall)
                Text(question.hint!!, style = MaterialTheme.typography.bodyMedium)
            }

            Divider()

            question.answers.forEachIndexed { index, answer ->
                val marker = when {
                    state.selectedAnswerIndex == index && state.awaitingNextQuestion ->
                        if (index == question.correctIndex) "✅" else "❌"
                    state.eliminatedAnswers.contains(index) -> "🚫"
                    else -> "•"
                }
                Text("$marker $answer", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

@Composable
private fun BuzzStatus(state: TriviaGameUiState) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Box(modifier = Modifier.padding(16.dp)) {
            when {
                state.buzzingTeamId != null -> {
                    val team = state.teams.firstOrNull { it.id == state.buzzingTeamId }
                    Text("${team?.name ?: "Equipo"} tiene el turno para responder")
                }
                state.awaitingBuzz -> Text("Esperando que algún equipo presione el botón...")
                else -> Text("Pregunta activa")
            }
        }
    }
}

@Composable
private fun TeamStandings(state: TriviaGameUiState) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Marcador", style = MaterialTheme.typography.titleMedium)
        state.teams.forEach { team ->
            Card {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(team.name, style = MaterialTheme.typography.bodyLarge)
                    Text("${team.score} pts")
                }
            }
        }
    }
}

@Composable
private fun FinishedSection(state: TriviaGameUiState, onPlayAgain: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Partida finalizada", style = MaterialTheme.typography.titleMedium)
        TeamStandings(state = state)
        Button(onClick = onPlayAgain) { Text("Jugar otra vez") }
    }
}
