package com.example.juegosdemesa.features.trivia.viewmodel

import com.example.juegosdemesa.features.trivia.model.TriviaQuestion
import com.example.juegosdemesa.features.trivia.model.TriviaConnectionMode
import com.example.juegosdemesa.features.trivia.model.TriviaGameMode
import com.example.juegosdemesa.features.trivia.model.TriviaGamePhase
import com.example.juegosdemesa.features.trivia.model.TriviaTeamState

/**
 * Estado central del juego de trivia.
 * Controla las fases, turnos, preguntas y progreso tanto en modo local como multijugador.
 */
data class TriviaGameUiState(
    val mode: TriviaGameMode,
    val connectionMode: TriviaConnectionMode,
    val leaderDeviceId: String? = null,
    val localDeviceId: String,
    val phase: TriviaGamePhase = TriviaGamePhase.LOBBY,
    val teams: List<TriviaTeamState> = emptyList(),
    val currentTeamIndex: Int = 0,
    val currentQuestionIndex: Int = -1,
    val totalQuestions: Int = 0,
    val currentQuestion: TriviaQuestion? = null,
    val eliminatedAnswers: Set<Int> = emptySet(),
    val attemptedTeams: Set<String> = emptySet(),
    val showHint: Boolean = false,
    val selectedAnswerIndex: Int? = null,
    val awaitingNextQuestion: Boolean = false,
    val awaitingBuzz: Boolean = false,
    val buzzingTeamId: String? = null,
    val questionVisibleToTeams: Boolean = false,
    val gameFinished: Boolean = false,
    val lastActionMessage: String? = null
)
