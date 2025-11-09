package com.example.juegosdemesa.features.trivia.viewmodel

import android.content.Context
import android.os.Bundle
import androidx.lifecycle.AbstractSavedStateViewModelFactory
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.NavBackStackEntry
import com.example.juegosdemesa.features.trivia.data.TriviaRepository
import com.example.juegosdemesa.features.trivia.model.TriviaConnectionMode
import com.example.juegosdemesa.features.trivia.sync.TriviaCommunicator

/**
 * Factory que crea el TriviaGameViewModel con soporte para todos los modos:
 * - SINGLE_DEVICE (sin comunicador)
 * - MULTI_DEVICE_HOST (usa TriviaCommunicator)
 * - MULTI_DEVICE_TEAM (usa otro ViewModel)
 */
class TriviaGameViewModelFactory(
    private val context: Context,
    private val owner: NavBackStackEntry,
    private val repository: TriviaRepository = TriviaRepository()
) : AbstractSavedStateViewModelFactory(owner, owner.arguments ?: Bundle()) {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        key: String,
        modelClass: Class<T>,
        handle: SavedStateHandle
    ): T {
        // Verificar clase destino
        if (!modelClass.isAssignableFrom(TriviaGameViewModel::class.java)) {
            throw IllegalArgumentException("Clase desconocida: ${modelClass.name}")
        }

        // Detectar modo de conexión desde los argumentos
        val connectionModeString = owner.arguments?.getString("connectionMode") ?: ""
        val connectionMode = try {
            TriviaConnectionMode.valueOf(connectionModeString.uppercase())
        } catch (_: Exception) {
            TriviaConnectionMode.SINGLE_DEVICE
        }

        // Crear communicator solo si el modo es HOST
        val communicator = when (connectionMode) {
            TriviaConnectionMode.MULTI_DEVICE_HOST -> TriviaCommunicator(context)
            else -> null
        }

        return TriviaGameViewModel(handle, repository, communicator) as T
    }
}
