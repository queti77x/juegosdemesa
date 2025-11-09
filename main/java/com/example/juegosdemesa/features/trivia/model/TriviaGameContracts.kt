package com.example.juegosdemesa.features.trivia.model

import kotlinx.serialization.Serializable

enum class TriviaConnectionMode {
    SINGLE_DEVICE,
    MULTI_DEVICE_HOST,
    MULTI_DEVICE_TEAM
}

enum class TriviaGamePhase {
    LOBBY,
    WAITING_BUZZ,
    QUESTION_PRESENTED,
    AWAITING_ANSWER,
    ROUND_RESOLUTION,
    FINISHED
}

@Serializable
data class TriviaQuestion(
    val id: String,
    val question: String,
    val category: String,
    val answers: List<String>,
    val correctIndex: Int,
    val hint: String? = null
) {
    init {
        require(answers.size == 4) { "Cada pregunta debe tener 4 opciones." }
        require(answers.distinct().size == 4) { "Las opciones no pueden repetirse." }
        require(correctIndex in answers.indices) { "Índice de respuesta correcta inválido." }
    }
}

data class TriviaTeamState(
    val id: String,
    val name: String,
    val score: Int = 0,
    val lifelines: TriviaLifelinesState = TriviaLifelinesState(),
    val deviceId: String? = null,
    val hasBuzzed: Boolean = false
)

data class TriviaLifelinesState(
    val fiftyFiftyUsed: Boolean = false,
    val hintUsed: Boolean = false,
    val skipUsed: Boolean = false
)