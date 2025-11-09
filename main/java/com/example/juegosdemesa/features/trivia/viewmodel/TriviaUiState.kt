package com.example.juegosdemesa.features.trivia.viewmodel

import com.example.juegosdemesa.features.trivia.model.TriviaQuestion

data class TriviaUiState(
    val currentQuestion: TriviaQuestion? = null,
    val currentIndex: Int = 0,
    val totalQuestions: Int = 0,
    val score: Int = 0,
    val isAnswerSelected: Boolean = false,
    val selectedAnswerIndex: Int? = null,
    val isAnswerCorrect: Boolean? = null,
    val gameFinished: Boolean = false
)