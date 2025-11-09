package com.example.juegosdemesa.features.trivia.viewmodel

import androidx.lifecycle.ViewModel
import com.example.juegosdemesa.features.trivia.model.TriviaQuestion
import com.example.juegosdemesa.features.trivia.data.TriviaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TriviaViewModel(
    private val repository: TriviaRepository = TriviaRepository()
) : ViewModel() {

    private val questions: List<TriviaQuestion> = repository.getQuestions()

    private val _uiState = MutableStateFlow(
        TriviaUiState(
            currentQuestion = questions.firstOrNull(),
            currentIndex = 0,
            totalQuestions = questions.size
        )
    )
    // exposición segura: asStateFlow()
    val uiState: StateFlow<TriviaUiState> = _uiState.asStateFlow()

    fun submitAnswer(selectedIndex: Int) {
        val currentQuestion = _uiState.value.currentQuestion ?: return
        val isCorrect = selectedIndex == currentQuestion.correctIndex

        _uiState.update { state ->
            state.copy(
                selectedAnswerIndex = selectedIndex,
                isAnswerSelected = true,
                isAnswerCorrect = isCorrect,
                score = if (isCorrect) state.score + 1 else state.score
            )
        }
    }

    fun goToNextQuestion() {
        val nextIndex = _uiState.value.currentIndex + 1
        if (nextIndex >= questions.size) {
            // Fin del juego
            _uiState.update { state ->
                state.copy(
                    gameFinished = true,
                    currentQuestion = null
                )
            }
        } else {
            _uiState.update {
                it.copy(
                    currentIndex = nextIndex,
                    currentQuestion = questions[nextIndex],
                    isAnswerSelected = false,
                    selectedAnswerIndex = null,
                    isAnswerCorrect = null
                )
            }
        }
    }

    fun restartGame() {
        _uiState.update {
            it.copy(
                currentQuestion = questions.firstOrNull(),
                currentIndex = 0,
                score = 0,
                isAnswerSelected = false,
                selectedAnswerIndex = null,
                isAnswerCorrect = null,
                gameFinished = false
            )
        }
    }
}
