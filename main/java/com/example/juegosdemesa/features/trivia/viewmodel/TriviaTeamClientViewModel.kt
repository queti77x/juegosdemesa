package com.example.juegosdemesa.features.trivia.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.juegosdemesa.features.trivia.sync.TriviaCommunicator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

/**
 * Estado UI del cliente (modo MULTI_DEVICE_TEAM)
 */
data class TriviaTeamClientUiState(
    val teamName: String = "Equipo",
    val failedToConnect: Boolean = false,
    val waitingForHost: Boolean = true,
    val canBuzz: Boolean = false,
    val awaitingQuestion: Boolean = true,
    val canAnswer: Boolean = false,
    val currentQuestion: String = "",
    val currentAnswers: List<String> = emptyList(),
    val eliminatedAnswers: Set<Int> = emptySet(),
    val lastMessage: String? = null
)

/**
 * ViewModel del cliente del juego de trivia.
 * Recibe las preguntas del host y envía respuestas vía TriviaCommunicator (Nearby).
 */
class TriviaTeamClientViewModel(
    application: Application
) : AndroidViewModel(application) {

    // Comunicación Nearby
    private val communicator = TriviaCommunicator(application.applicationContext)

    // Estado UI
    private val _uiState = MutableStateFlow(TriviaTeamClientUiState())
    val uiState: StateFlow<TriviaTeamClientUiState> = _uiState.asStateFlow()

    init {
        observeConnection()
        observeIncomingMessages()
    }

    // ============================================================
    // CONEXIÓN
    // ============================================================

    /**
     * Conecta el cliente al host con el nombre de equipo dado.
     */
    fun connectToHost(teamName: String) {
        _uiState.value = _uiState.value.copy(
            teamName = teamName,
            waitingForHost = true,
            failedToConnect = false,
            lastMessage = "Intentando conectar con el host..."
        )
        communicator.startDiscovery(teamName)
    }

    /**
     * Reintenta la conexión al host en caso de fallo.
     */
    fun retryConnection() {
        val name = _uiState.value.teamName
        disconnect()
        connectToHost(name)
    }

    /**
     * Observa los cambios en el estado de conexión.
     */
    private fun observeConnection() {
        viewModelScope.launch {
            communicator.connectedEndpoints.collectLatest { endpoints ->
                if (endpoints.isEmpty()) {
                    _uiState.update {
                        it.copy(
                            failedToConnect = true,
                            waitingForHost = false,
                            lastMessage = "No se pudo conectar al host."
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(
                            failedToConnect = false,
                            waitingForHost = false,
                            lastMessage = "Conectado al host. Esperando inicio..."
                        )
                    }
                }
            }
        }
    }

    // ============================================================
    // RECEPCIÓN DE MENSAJES
    // ============================================================

    private fun observeIncomingMessages() {
        viewModelScope.launch {
            communicator.incomingMessages.collectLatest { msg ->
                msg?.let { handleIncomingMessage(it) }
            }
        }
    }

    /**
     * Procesa los mensajes que llegan del host.
     */
    private fun handleIncomingMessage(message: String) {
        Log.d("TriviaTeamVM", "📩 Mensaje recibido: $message")

        when {
            message.startsWith("QUESTION:") -> handleQuestionMessage(message)
            message.startsWith("RESULT:") -> handleResultMessage(message)
            message.startsWith("BUZZ:") -> handleBuzzMessage(message)
            message.startsWith("INFO:") -> setMessage(message.removePrefix("INFO:"))
            message.startsWith("ERROR:") -> setMessage("⚠️ ${message.removePrefix("ERROR:")}")
            else -> setMessage("Mensaje recibido: $message")
        }
    }

    private fun handleQuestionMessage(message: String) {
        val content = message.removePrefix("QUESTION:")
        val parts = content.split("|")
        val questionText = parts.getOrNull(0) ?: "Pregunta desconocida"
        val answers = parts.getOrNull(1)?.split(";") ?: emptyList()

        _uiState.update {
            it.copy(
                currentQuestion = questionText,
                currentAnswers = answers,
                awaitingQuestion = false,
                canAnswer = true,
                canBuzz = false,
                eliminatedAnswers = emptySet(),
                lastMessage = "Nueva pregunta recibida"
            )
        }
    }

    private fun handleResultMessage(message: String) {
        val result = message.removePrefix("RESULT:")
        val correct = result.equals("CORRECT", ignoreCase = true)

        _uiState.update {
            it.copy(
                lastMessage = if (correct) "✅ ¡Respuesta correcta!" else "❌ Respuesta incorrecta",
                canAnswer = false,
                awaitingQuestion = true,
                canBuzz = false
            )
        }
    }

    private fun handleBuzzMessage(message: String) {
        when (message.removePrefix("BUZZ:")) {
            "ENABLE" -> _uiState.update {
                it.copy(canBuzz = true, lastMessage = "¡Presiona el botón para responder!")
            }
            "DISABLE" -> _uiState.update {
                it.copy(canBuzz = false, lastMessage = "Otro equipo fue más rápido.")
            }
        }
    }

    private fun setMessage(text: String) {
        _uiState.update { it.copy(lastMessage = text) }
    }

    // ============================================================
    // ENVÍO DE ACCIONES AL HOST
    // ============================================================

    fun sendBuzz() {
        if (_uiState.value.canBuzz) {
            communicator.sendMessage("BUZZ:${_uiState.value.teamName}")
            _uiState.update { it.copy(canBuzz = false, lastMessage = "Buzz enviado") }
        }
    }

    fun sendAnswer(index: Int) {
        val answer = _uiState.value.currentAnswers.getOrNull(index)
        if (answer != null) {
            communicator.sendMessage("ANSWER:${_uiState.value.teamName}|$answer")
            _uiState.update {
                it.copy(
                    canAnswer = false,
                    awaitingQuestion = true,
                    lastMessage = "Respuesta enviada: $answer"
                )
            }
        }
    }

    fun sendReadySignal() {
        communicator.sendMessage("READY:${_uiState.value.teamName}")
        _uiState.update { it.copy(lastMessage = "Esperando pregunta del host...") }
    }

    // ============================================================
    // DESCONECTAR
    // ============================================================

    fun disconnect() {
        communicator.stopAll()
        _uiState.update {
            it.copy(
                waitingForHost = true,
                canAnswer = false,
                awaitingQuestion = true,
                canBuzz = false,
                lastMessage = "Desconectado del host"
            )
        }
    }

    override fun onCleared() {
        communicator.stopAll()
        super.onCleared()
    }
}

// ============================================================
//  Extensión para actualizar fácilmente StateFlow
// ============================================================

private fun <T> MutableStateFlow<T>.update(transform: (T) -> T) {
    value = transform(value)
}
