package com.example.juegosdemesa.ui.navigation

import com.example.juegosdemesa.features.trivia.model.TriviaGameMode

/**
 * Define todas las rutas de navegación de la app GameMaster.
 * Incluye modos single-device, host (multi-dispositivo) y cliente (equipo).
 */
sealed class GameMasterDestination(val route: String) {

    // Pantallas base
    object Lobby : GameMasterDestination("lobby")
    object TriviaSetup : GameMasterDestination("trivia/setup")
    object Party : GameMasterDestination("party")

    // --- Modos de Trivia ---
    object TriviaGameSingle : GameMasterDestination("trivia/game/single/{mode}/{teamNames}") {
        fun createRoute(mode: TriviaGameMode, teamNames: List<String>): String {
            val encoded = teamNames.joinToString("|") { it.replace("|", "%7C") }
            return "trivia/game/single/${mode.name.lowercase()}/$encoded"
        }
    }

    object TriviaGameHost : GameMasterDestination("trivia/game/host/{mode}/{teamNames}") {
        fun createRoute(mode: TriviaGameMode, teamNames: List<String>): String {
            val encoded = teamNames.joinToString("|") { it.replace("|", "%7C") }
            return "trivia/game/host/${mode.name.lowercase()}/$encoded"
        }
    }

    object TriviaTeamJoin : GameMasterDestination("trivia/team/join")
    object TriviaTeamGame : GameMasterDestination("trivia/team/game")

    companion object {
        const val MODE_ARG = "mode"
        const val TEAM_NAMES_ARG = "teamNames"
    }
}
