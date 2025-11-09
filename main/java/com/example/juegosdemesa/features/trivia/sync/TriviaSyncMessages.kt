package com.example.juegosdemesa.features.trivia.sync

import kotlinx.serialization.Serializable

@Serializable
sealed interface TriviaLobbyMessage {
    @Serializable
    data class JoinRequest(val provisionalName: String) : TriviaLobbyMessage
    @Serializable
    data class JoinAccepted(val teamId: String, val assignedColor: Long) : TriviaLobbyMessage
    @Serializable
    data class LobbyUpdate(val teams: List<LobbyTeamSummary>, val leaderReady: Boolean) : TriviaLobbyMessage

    @Serializable
    data class LobbyTeamSummary(
        val teamId: String,
        val displayName: String,
        val score: Int
    )
}

@Serializable
sealed interface TriviaGameMessage {
    @Serializable
    data class NewQuestion(
        val id: String,
        val question: String,
        val category: String,
        val answers: List<String>,
        val showToTeams: Boolean
    ) : TriviaGameMessage

    @Serializable
    data class BuzzerOpened(val timestamp: Long) : TriviaGameMessage

    @Serializable
    data class BuzzerResult(val winningTeamId: String) : TriviaGameMessage

    @Serializable
    data class AnswerWindowOpen(val teamId: String) : TriviaGameMessage

    @Serializable
    data class AnswerResult(
        val teamId: String,
        val correct: Boolean,
        val correctIndex: Int,
        val updatedScores: List<TeamScoreSnapshot>
    ) : TriviaGameMessage

    @Serializable
    data class RoundSummary(
        val nextStarterTeamId: String?,
        val message: String
    ) : TriviaGameMessage

    @Serializable
    data class TeamScoreSnapshot(
        val teamId: String,
        val score: Int
    ) : TriviaGameMessage
}

@Serializable
sealed interface TriviaInboundMessage {
    @Serializable
    data class BuzzerPressed(val teamId: String, val timestamp: Long) : TriviaInboundMessage

    @Serializable
    data class AnswerSelected(val teamId: String, val optionIndex: Int) : TriviaInboundMessage

    @Serializable
    data class LifelineRequested(val teamId: String, val type: String) : TriviaInboundMessage
}