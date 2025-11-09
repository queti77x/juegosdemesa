package com.example.juegosdemesa.features.trivia.viewmodel

import android.app.Application
import android.os.Bundle
import androidx.lifecycle.AbstractSavedStateViewModelFactory
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.NavBackStackEntry

/**
 * Factory actualizado para TriviaTeamClientViewModel.
 *
 * Soporta el constructor con Application.
 * Evita errores "NoSuchMethodException" al crear el ViewModel.
 * Compatible con Navigation Compose.
 */
class TriviaTeamClientViewModelFactory(
    private val application: Application,
    owner: NavBackStackEntry
) : AbstractSavedStateViewModelFactory(owner, owner.arguments ?: Bundle()) {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        key: String,
        modelClass: Class<T>,
        handle: SavedStateHandle
    ): T {
        if (!modelClass.isAssignableFrom(TriviaTeamClientViewModel::class.java)) {
            throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }

        return try {
            // ✅ Usa el constructor con Application (AndroidViewModel)
            val ctor = TriviaTeamClientViewModel::class.java.getDeclaredConstructor(Application::class.java)
            ctor.isAccessible = true
            ctor.newInstance(application) as T
        } catch (e: NoSuchMethodException) {
            // 🔄 Si falla, intenta usar el constructor sin parámetros (fallback)
            try {
                val noArgCtor = TriviaTeamClientViewModel::class.java.getDeclaredConstructor()
                noArgCtor.isAccessible = true
                noArgCtor.newInstance() as T
            } catch (ex: Exception) {
                throw RuntimeException("❌ No se pudo instanciar TriviaTeamClientViewModel correctamente", ex)
            }
        } catch (e: Exception) {
            throw RuntimeException("❌ Error creando TriviaTeamClientViewModel", e)
        }
    }
}
