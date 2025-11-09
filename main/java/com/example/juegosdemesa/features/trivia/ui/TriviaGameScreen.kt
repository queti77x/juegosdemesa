package com.example.juegosdemesa.features.trivia.ui

import android.media.MediaPlayer
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.juegosdemesa.R
import com.example.juegosdemesa.features.trivia.model.LifelineType
import com.example.juegosdemesa.features.trivia.model.TriviaTeamState
import com.example.juegosdemesa.features.trivia.viewmodel.TriviaGameUiState
import com.example.juegosdemesa.features.trivia.viewmodel.TriviaGameViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Pantalla principal del juego de trivia con sonidos, comodines y temporizador.
 */
@Composable
fun TriviaGameScreen(
    onExitToLobby: () -> Unit,
    viewModel: TriviaGameViewModel
) {
    val state by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    // 🎵 Controlador de música de tensión
    var tensionPlayer by remember { mutableStateOf<MediaPlayer?>(null) }

    // Temporizador (15 segundos por turno)
    val timeLimit = 35
    var remainingTime by remember { mutableStateOf(timeLimit) }

    // ============================================================
    // 🎶 Función auxiliar: fade out + stop
    // ============================================================
    fun fadeOutAndStop(player: MediaPlayer?) {
        if (player == null) return
        scope.launch {
            try {
                var volume = 1.0f
                while (volume > 0f) {
                    player.setVolume(volume, volume)
                    volume -= 0.1f
                    delay(100)
                }
                player.stop()
                player.release()
            } catch (_: Exception) {
            }
        }
    }

    // ============================================================
    // 🧩 Snackbar con mensajes del juego
    // ============================================================
    LaunchedEffect(state.lastActionMessage) {
        val message = state.lastActionMessage
        if (!message.isNullOrBlank() && !state.gameFinished) {
            snackbarHostState.showSnackbar(message)
        }
    }

    // ============================================================
    // 🔊 Efectos de sonido al responder
    // ============================================================
    LaunchedEffect(state.selectedAnswerIndex, state.awaitingNextQuestion) {
        val question = state.currentQuestion
        val selected = state.selectedAnswerIndex
        if (state.awaitingNextQuestion && question != null && selected != null) {
            fadeOutAndStop(tensionPlayer)
            tensionPlayer = null

            if (selected == question.correctIndex) {
                MediaPlayer.create(context, R.raw.correct_sound)?.apply {
                    setOnCompletionListener { it.release() }
                    start()
                }
            } else {
                MediaPlayer.create(context, R.raw.wrong_sound)?.apply {
                    setOnCompletionListener { it.release() }
                    start()
                }
            }
        }
    }

    // ============================================================
    // 🎶 Música de tensión mientras la pregunta está activa
    // ============================================================
    LaunchedEffect(state.currentQuestionIndex) {
        fadeOutAndStop(tensionPlayer)
        tensionPlayer = null
        remainingTime = timeLimit

        if (!state.awaitingNextQuestion && !state.gameFinished && state.currentQuestion != null) {
            val player = MediaPlayer.create(context, R.raw.tension_music)
            player.isLooping = true
            runCatching { player.start() }
            tensionPlayer = player
        }
    }

    // ============================================================
    // ⏳ Temporizador del turno actual
    // ============================================================
    LaunchedEffect(state.currentQuestionIndex, state.awaitingNextQuestion) {
        if (state.awaitingNextQuestion || state.gameFinished) return@LaunchedEffect
        remainingTime = timeLimit
        while (remainingTime > 0 && !state.awaitingNextQuestion && !state.gameFinished) {
            delay(1000)
            remainingTime--
        }
        if (remainingTime <= 0 && !state.awaitingNextQuestion && !state.gameFinished) {
            fadeOutAndStop(tensionPlayer)
            tensionPlayer = null
            // sonido de tiempo agotado
            MediaPlayer.create(context, R.raw.time_up)?.apply {
                setOnCompletionListener { it.release() }
                start()
            }
            snackbarHostState.showSnackbar("⏰ ¡Tiempo agotado! Turno perdido.")
            viewModel.goToNextQuestion()
        }
    }

    // ============================================================
    // 🛑 Detener música al finalizar partida
    // ============================================================
    LaunchedEffect(state.gameFinished) {
        if (state.gameFinished) {
            fadeOutAndStop(tensionPlayer)
            tensionPlayer = null
        }
    }

    // ============================================================
    // 🏁 Pantalla de resultado final
    // ============================================================
    if (state.gameFinished) {
        TriviaResultDialog(
            teams = state.teams,
            onPlayAgain = {
                fadeOutAndStop(tensionPlayer)
                tensionPlayer = null
                viewModel.restartGame()
            },
            onExit = {
                fadeOutAndStop(tensionPlayer)
                tensionPlayer = null
                onExitToLobby()
            }
        )
    }

    // ============================================================
    // 🧩 Interfaz principal del juego
    // ============================================================
    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            TriviaGameContent(
                state = state,
                remainingTime = remainingTime,
                onAnswer = viewModel::submitAnswer,
                onUseLifeline = viewModel::useLifeline,
                onNextQuestion = {
                    fadeOutAndStop(tensionPlayer)
                    tensionPlayer = null
                    viewModel.goToNextQuestion()
                },
                onExit = {
                    fadeOutAndStop(tensionPlayer)
                    tensionPlayer = null
                    onExitToLobby()
                }
            )
        }
    }
}

@Composable
private fun TriviaGameContent(
    state: TriviaGameUiState,
    remainingTime: Int,
    onAnswer: (Int) -> Unit,
    onUseLifeline: (LifelineType) -> Unit,
    onNextQuestion: () -> Unit,
    onExit: () -> Unit
) {
    val question = state.currentQuestion
    val timeProgress = remainingTime / 15f

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            TopBar(onExit = onExit)
            Scoreboard(teams = state.teams, currentTeamIndex = state.currentTeamIndex)

            if (question == null) {
                Text("Cargando pregunta...", style = MaterialTheme.typography.bodyLarge)
                return@item
            }

            TurnBanner(
                teamName = state.teams.getOrNull(state.currentTeamIndex)?.name.orEmpty(),
                awaitingNext = state.awaitingNextQuestion
            )

            // ⏱️ Barra de tiempo
            if (!state.awaitingNextQuestion && !state.gameFinished) {
                LinearProgressIndicator(
                    progress = timeProgress,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp),
                    color = if (remainingTime > 5) Color(0xFF4CAF50) else Color(0xFFE53935)
                )
                Text(
                    text = "Tiempo restante: $remainingTime s",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            QuestionCard(
                index = state.currentQuestionIndex + 1,
                total = state.totalQuestions,
                question = question.question,
                category = question.category
            )

            if (state.showHint && !question.hint.isNullOrBlank()) {
                HintCard(hint = question.hint!!)
            }

            LifelineRow(
                team = state.teams[state.currentTeamIndex],
                awaitingNext = state.awaitingNextQuestion,
                onUse = onUseLifeline
            )
        }

        // Las respuestas se muestran como ítems del LazyColumn
        itemsIndexed(state.currentQuestion?.answers ?: emptyList()) { index, answer ->
            if (index !in state.eliminatedAnswers) {
                val isSelected = state.selectedAnswerIndex == index
                val isCorrect = index == state.currentQuestion?.correctIndex
                val awaitingNext = state.awaitingNextQuestion

                val backgroundColor = when {
                    awaitingNext && isCorrect -> Color(0xFF4CAF50)
                    awaitingNext && isSelected && !isCorrect -> Color(0xFFE57373)
                    isSelected -> MaterialTheme.colorScheme.primary
                    else -> MaterialTheme.colorScheme.surface
                }
                val textColor = when {
                    awaitingNext && (isCorrect || isSelected) -> Color.White
                    isSelected -> MaterialTheme.colorScheme.onPrimary
                    else -> MaterialTheme.colorScheme.onSurface
                }

                Card(
                    onClick = { if (!awaitingNext) onAnswer(index) },
                    colors = CardDefaults.cardColors(containerColor = backgroundColor),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = answer,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyLarge,
                        color = textColor
                    )
                }
            }
        }

        if (state.awaitingNextQuestion) {
            item {
                Box(modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = onNextQuestion,
                        modifier = Modifier.align(Alignment.CenterEnd)
                    ) {
                        Text("Siguiente pregunta")
                        Icon(Icons.Default.ArrowForward, contentDescription = null)
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(32.dp)) }
    }
}

@Composable
private fun TopBar(onExit: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Trivia GameMaster", style = MaterialTheme.typography.headlineSmall)
        FilledIconButton(onClick = onExit) {
            Icon(imageVector = Icons.Default.Home, contentDescription = "Volver al lobby")
        }
    }
}

@Composable
private fun Scoreboard(
    teams: List<TriviaTeamState>,
    currentTeamIndex: Int
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Marcador", style = MaterialTheme.typography.titleMedium)
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            teams.forEachIndexed { index, team ->
                Card(
                    colors = if (index == currentTeamIndex)
                        CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                    else CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(team.name, style = MaterialTheme.typography.titleMedium)
                        Text("${team.score} pts", style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
    }
}

@Composable
private fun TurnBanner(teamName: String, awaitingNext: Boolean) {
    val text = if (awaitingNext) {
        "Preparados para la siguiente pregunta..."
    } else {
        "Turno de $teamName"
    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.secondaryContainer)
            .padding(12.dp)
    ) {
        Text(text, style = MaterialTheme.typography.titleMedium)
    }
}

@Composable
private fun QuestionCard(index: Int, total: Int, question: String, category: String) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Pregunta $index de $total",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = question,
                style = MaterialTheme.typography.titleLarge
            )
            Divider()
            Text(
                text = "Categoría: $category",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun HintCard(hint: String) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Pista", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text(hint, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
private fun LifelineRow(
    team: TriviaTeamState,
    awaitingNext: Boolean,
    onUse: (LifelineType) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Comodines", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            AssistChip(
                onClick = { onUse(LifelineType.FIFTY_FIFTY) },
                enabled = !team.lifelines.fiftyFiftyUsed && !awaitingNext,
                label = { Text(LifelineType.FIFTY_FIFTY.label) }
            )
            AssistChip(
                onClick = { onUse(LifelineType.HINT) },
                enabled = !team.lifelines.hintUsed && !awaitingNext,
                label = { Text(LifelineType.HINT.label) }
            )
            AssistChip(
                onClick = { onUse(LifelineType.SKIP) },
                enabled = !team.lifelines.skipUsed && !awaitingNext,
                label = { Text(LifelineType.SKIP.label) }
            )
        }
    }
}

@Composable
private fun TriviaResultDialog(
    teams: List<TriviaTeamState>,
    onPlayAgain: () -> Unit,
    onExit: () -> Unit
) {
    val sorted = teams.sortedByDescending { it.score }
    val topScore = sorted.firstOrNull()?.score ?: 0
    val winners = sorted.filter { it.score == topScore }

    AlertDialog(
        onDismissRequest = {},
        title = { Text("Resultados de la partida") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                when {
                    winners.size > 1 -> Text("Empate entre ${winners.joinToString { it.name }} con $topScore puntos.")
                    winners.size == 1 -> Text("¡${winners.first().name} gana con $topScore puntos!")
                    else -> Text("No hubo puntos. ¡Hora de la revancha!")
                }
                Divider()
                sorted.forEach { team ->
                    Text("${team.name}: ${team.score} puntos")
                }
            }
        },
        confirmButton = {
            Button(onClick = onPlayAgain) { Text("Jugar otra vez") }
        },
        dismissButton = {
            Button(onClick = onExit) { Text("Volver al lobby") }
        }
    )
}
