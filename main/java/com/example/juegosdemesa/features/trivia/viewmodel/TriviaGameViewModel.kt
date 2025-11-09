package com.example.juegosdemesa.features.trivia.viewmodel

import android.net.Uri
import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.juegosdemesa.features.trivia.model.TriviaConnectionMode
import com.example.juegosdemesa.features.trivia.model.TriviaGamePhase
import com.example.juegosdemesa.features.trivia.model.TriviaLifelinesState
import com.example.juegosdemesa.features.trivia.model.TriviaQuestion
import com.example.juegosdemesa.features.trivia.data.TriviaRepository
import com.example.juegosdemesa.features.trivia.model.TriviaTeamState
import com.example.juegosdemesa.features.trivia.model.*
import com.example.juegosdemesa.features.trivia.sync.TriviaCommunicator
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import kotlin.math.max

/**
 * ViewModel principal del juego (anfitrión o un solo dispositivo).
 * Maneja preguntas, equipos, turnos y comunicación mediante Nearby Connections.
 */
class TriviaGameViewModel(
    private val savedStateHandle: SavedStateHandle,
    private val repository: TriviaRepository = TriviaRepository(),
    private val communicator: TriviaCommunicator? = null
) : ViewModel() {

    private val mode: TriviaGameMode
    private val connectionMode: TriviaConnectionMode
    private val leader: Boolean
    private var questions: List<TriviaQuestion> = emptyList()
    private var buzzerTimeoutJob: Job? = null

    private val _uiState = MutableStateFlow(
        TriviaGameUiState(
            mode = TriviaGameMode.COMPETITIVE,
            connectionMode = TriviaConnectionMode.SINGLE_DEVICE,
            leaderDeviceId = null,
            localDeviceId = UUID.randomUUID().toString()
        )
    )
    val uiState: StateFlow<TriviaGameUiState> = _uiState.asStateFlow()

    val connectedTeams: StateFlow<List<String>>
        get() = communicator?.connectedEndpoints ?: MutableStateFlow(emptyList())

    // ============================================================
    //  INICIALIZACIÓN
    // ============================================================

    init {
        mode = resolveGameMode(savedStateHandle.get<String>("mode"))
        connectionMode = resolveConnectionMode(savedStateHandle.get<String>("connectionMode"))

        val localDeviceId = savedStateHandle.get<String>("localDeviceId")
            ?: UUID.randomUUID().toString().also { savedStateHandle["localDeviceId"] = it }

        leader = connectionMode != TriviaConnectionMode.MULTI_DEVICE_TEAM

        _uiState.update {
            it.copy(
                mode = mode,
                connectionMode = connectionMode,
                leaderDeviceId = if (leader) localDeviceId else null,
                localDeviceId = localDeviceId
            )
        }

        // Carga preguntas de manera asíncrona
        viewModelScope.launch {
            questions = repository.getQuestions()
            if (questions.isNotEmpty() && _uiState.value.totalQuestions == 0) {
                _uiState.update { it.copy(totalQuestions = questions.size) }
            }
        }

        communicator?.let {
            Log.d("TriviaGameVM", "🎮 Iniciando communicator para $connectionMode")
            if (leader) it.startAdvertising("Trivia Host") else it.startDiscovery("Equipo Cliente")
        }

        if (leader) startNewGameForLeader()
        else _uiState.update { it.copy(phase = TriviaGamePhase.LOBBY) }

        communicator?.let { comm ->
            viewModelScope.launch {
                comm.incomingMessages.collect { msg -> msg?.let { handleIncomingMessage(it) } }
            }
        }
    }

    override fun onCleared() {
        communicator?.stopAll()
        super.onCleared()
    }

    // ============================================================
    //  INICIO DEL JUEGO (HOST)
    // ============================================================

    private fun startNewGameForLeader() {
        val teamNames = loadTeamNames()
        val teams = buildTeams(teamNames)

        if (questions.isEmpty()) {
            questions = repository.getQuestions()
        }

        if (questions.isEmpty()) {
            _uiState.update { it.copy(gameFinished = true, lastActionMessage = "No hay preguntas disponibles.") }
            return
        }

        _uiState.update {
            it.copy(
                teams = teams,
                currentTeamIndex = 0,
                currentQuestionIndex = -1,
                totalQuestions = questions.size,
                phase = TriviaGamePhase.QUESTION_PRESENTED
            )
        }

        startNextQuestion(true)
    }

    private fun loadTeamNames(): List<String> {
        val rawValue = savedStateHandle.get<Any?>("teamNames")
        return when (rawValue) {
            is Array<*> -> rawValue.filterIsInstance<String>()
            is String -> rawValue.split("|").map { Uri.decode(it).trim() }.filter { it.isNotEmpty() }
            else -> emptyList()
        }
    }

    private fun buildTeams(names: List<String>): List<TriviaTeamState> {
        val validNames = when {
            names.isEmpty() && mode == TriviaGameMode.COOPERATIVE -> listOf("Equipo Único")
            names.isEmpty() -> listOf("Equipo 1", "Equipo 2")
            else -> names
        }

        return validNames.mapIndexed { index, name ->
            TriviaTeamState(
                id = UUID.randomUUID().toString(),
                name = name.ifBlank { "Equipo ${index + 1}" }
            )
        }
    }

    // ============================================================
    //  FLUJO DE PREGUNTAS Y TURNOS
    // ============================================================

    fun startNextQuestion(advanceIndex: Boolean = true) {
        val state = _uiState.value
        val nextQuestionIndex = if (advanceIndex) state.currentQuestionIndex + 1 else state.currentQuestionIndex

        if (questions.isEmpty()) {
            startNewGameForLeader()
            return
        }

        if (nextQuestionIndex >= questions.size) {
            _uiState.update {
                it.copy(
                    gameFinished = true,
                    phase = TriviaGamePhase.FINISHED,
                    awaitingNextQuestion = false,
                    lastActionMessage = "Partida terminada."
                )
            }
            communicator?.broadcastMessage("INFO:Juego terminado")
            return
        }

        val nextTeamIndex = if (state.teams.isNotEmpty()) {
            val current = if (state.currentTeamIndex < 0) 0 else state.currentTeamIndex
            (current + 1) % state.teams.size
        } else 0

        val question = questions[nextQuestionIndex]

        _uiState.update {
            it.copy(
                currentQuestionIndex = nextQuestionIndex,
                currentQuestion = question,
                currentTeamIndex = nextTeamIndex,
                eliminatedAnswers = emptySet(),
                attemptedTeams = emptySet(),
                showHint = false,
                selectedAnswerIndex = null,
                awaitingNextQuestion = false,
                phase = TriviaGamePhase.QUESTION_PRESENTED,
                lastActionMessage = if (it.teams.isNotEmpty()) "Turno de ${it.teams[nextTeamIndex].name}" else null
            )
        }

        if (leader && communicator != null) {
            val message = "QUESTION:${question.question}|${question.answers.joinToString(";")}"
            communicator.broadcastMessage(message)
        }
    }

    fun submitAnswer(answerIndex: Int) {
        val question = _uiState.value.currentQuestion ?: return
        val state = _uiState.value
        val teamIndex = state.currentTeamIndex
        val team = state.teams.getOrNull(teamIndex) ?: return
        val isCorrect = answerIndex == question.correctIndex

        val updatedTeams = state.teams.mapIndexed { i, t ->
            if (i == teamIndex) {
                t.copy(score = if (isCorrect) t.score + 1 else max(0, t.score - 1))
            } else t
        }

        _uiState.update {
            it.copy(
                teams = updatedTeams,
                selectedAnswerIndex = answerIndex,
                awaitingNextQuestion = true,
                lastActionMessage = if (isCorrect)
                    "✅ ${team.name} respondió correctamente"
                else "❌ ${team.name} falló la pregunta"
            )
        }

        if (leader && communicator != null) {
            communicator.broadcastMessage("RESULT:${team.name}:${if (isCorrect) "CORRECT" else "WRONG"}")
        }
    }

    fun goToNextQuestion() = startNextQuestion(true)

    fun restartGame() {
        if (questions.isEmpty()) {
            questions = repository.getQuestions()
        }

        if (questions.isEmpty()) {
            _uiState.update { it.copy(gameFinished = true, lastActionMessage = "No hay preguntas disponibles.") }
            return
        }

        val resetTeams = _uiState.value.teams.map {
            it.copy(score = 0, lifelines = it.lifelines.reset())
        }

        _uiState.update {
            it.copy(
                teams = resetTeams,
                currentQuestionIndex = -1,
                currentTeamIndex = 0,
                gameFinished = false
            )
        }

        startNextQuestion(true)
    }

    // ============================================================
    //  COMODINES (por equipo)
    // ============================================================

    fun useLifeline(type: LifelineType) {
        val state = _uiState.value
        val currentIndex = state.currentTeamIndex
        val team = state.teams.getOrNull(currentIndex) ?: return

        when (type) {
            LifelineType.FIFTY_FIFTY -> handleFiftyFifty(currentIndex)
            LifelineType.HINT -> handleHint(currentIndex)
            LifelineType.SKIP -> handleSkip(currentIndex)
        }
    }

    private fun handleFiftyFifty(teamIndex: Int) {
        val state = _uiState.value
        val question = state.currentQuestion ?: return
        val team = state.teams[teamIndex]

        if (team.lifelines.fiftyFiftyUsed) {
            setMessage("${team.name} ya usó su 50/50.")
            return
        }

        val incorrect = question.answers.indices.filter { it != question.correctIndex }
        if (incorrect.size <= 1) {
            setMessage("No hay suficientes respuestas para aplicar 50/50.")
            return
        }

        val toKeep = incorrect.random()
        val eliminated = question.answers.indices.filterNot {
            it == question.correctIndex || it == toKeep
        }.toSet()

        updateTeam(teamIndex) { it.copy(lifelines = it.lifelines.copy(fiftyFiftyUsed = true)) }
        _uiState.update {
            it.copy(
                eliminatedAnswers = eliminated,
                lastActionMessage = "${team.name} usó 50/50."
            )
        }
    }

    private fun handleHint(teamIndex: Int) {
        val question = _uiState.value.currentQuestion ?: return
        val team = _uiState.value.teams[teamIndex]

        if (team.lifelines.hintUsed) {
            setMessage("${team.name} ya usó su pista.")
            return
        }

        if (question.hint.isNullOrBlank()) {
            setMessage("Esta pregunta no tiene pista disponible.")
            return
        }

        updateTeam(teamIndex) { it.copy(lifelines = it.lifelines.copy(hintUsed = true)) }
        _uiState.update { it.copy(showHint = true, lastActionMessage = "${team.name} usó una pista.") }
    }

    private fun handleSkip(teamIndex: Int) {
        val team = _uiState.value.teams[teamIndex]

        if (team.lifelines.skipUsed) {
            setMessage("${team.name} ya usó su comodín de saltar.")
            return
        }

        updateTeam(teamIndex) { it.copy(lifelines = it.lifelines.copy(skipUsed = true)) }
        _uiState.update {
            it.copy(
                awaitingNextQuestion = true,
                lastActionMessage = "${team.name} saltó la pregunta."
            )
        }

        viewModelScope.launch {
            delay(1000)
            startNextQuestion(true)
        }
    }

    private fun updateTeam(index: Int, transform: (TriviaTeamState) -> TriviaTeamState) {
        _uiState.update { state ->
            val updated = state.teams.mapIndexed { i, team -> if (i == index) transform(team) else team }
            state.copy(teams = updated)
        }
    }

    private fun setMessage(message: String) {
        _uiState.update { it.copy(lastActionMessage = message) }
        Log.d("TriviaGameVM", message)
    }

    // ============================================================
    //  COMUNICACIÓN
    // ============================================================

    fun sendMessageToClients(message: String) {
        communicator?.broadcastMessage(message)
    }

    private fun handleIncomingMessage(message: String) {
        Log.d("TriviaGameVM", "📩 Recibido: $message")
        when {
            message.startsWith("ANSWER:") -> {
                val data = message.removePrefix("ANSWER:")
                val parts = data.split("|")
                val teamName = parts.getOrNull(0) ?: "Equipo"
                val answer = parts.getOrNull(1) ?: "Sin respuesta"
                setMessage("$teamName respondió: $answer")
            }

            message.startsWith("READY:") -> setMessage("${message.removePrefix("READY:")} está listo para jugar.")
            message.startsWith("BUZZ:") -> setMessage("🔔 ${message.removePrefix("BUZZ:")} fue el primero en pulsar.")
            message.startsWith("TEAM_CONNECTED:") -> setMessage("Nuevo equipo conectado: ${message.removePrefix("TEAM_CONNECTED:")}")
            message == "ALL_DISCONNECTED" -> setMessage("⚠️ Todos los equipos se desconectaron.")
            else -> setMessage("Mensaje: $message")
        }
    }
}

// ============================================================
//  FUNCIONES AUXILIARES
// ============================================================

private fun resolveGameMode(param: String?): TriviaGameMode =
    TriviaGameMode.entries.firstOrNull { it.name.equals(param, ignoreCase = true) }
        ?: TriviaGameMode.COMPETITIVE

private fun resolveConnectionMode(param: String?): TriviaConnectionMode =
    TriviaConnectionMode.entries.firstOrNull { it.name.equals(param, ignoreCase = true) }
        ?: TriviaConnectionMode.SINGLE_DEVICE

// ============================================================
//  EXTENSIÓN: reset() para TriviaLifelinesState (comodines)
// ============================================================

private fun TriviaLifelinesState.reset(): TriviaLifelinesState {
    return TriviaLifelinesState(
        fiftyFiftyUsed = false,
        hintUsed = false,
        skipUsed = false
    )
}
