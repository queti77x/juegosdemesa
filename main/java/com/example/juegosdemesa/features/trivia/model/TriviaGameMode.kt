package com.example.juegosdemesa.features.trivia.model

enum class TriviaGameMode(val routeParam: String) {
    COMPETITIVE("competitive"),
    COOPERATIVE("coop");

    companion object {
        fun fromRouteParam(value: String): TriviaGameMode =
            values().firstOrNull { it.routeParam == value }
                ?: error("Modo de juego desconocido: $value")
    }
}