package com.example.juegosdemesa.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.juegosdemesa.features.lobby.ui.GameMasterHomeScreen
import com.example.juegosdemesa.features.party.ui.PartyModeScreen
import com.example.juegosdemesa.features.trivia.model.TriviaConnectionMode
import com.example.juegosdemesa.features.trivia.model.TriviaGameMode
import com.example.juegosdemesa.features.trivia.ui.*
import com.example.juegosdemesa.features.trivia.viewmodel.TriviaGameViewModel
import com.example.juegosdemesa.features.trivia.viewmodel.TriviaGameViewModelFactory
import com.example.juegosdemesa.features.trivia.viewmodel.TriviaTeamClientViewModel
import com.example.juegosdemesa.features.trivia.viewmodel.TriviaTeamClientViewModelFactory
import com.example.juegosdemesa.ui.navigation.GameMasterDestination
import com.example.juegosdemesa.ui.theme.GameMasterTheme

private const val TRIVIA_ROUTE_PATTERN = "trivia/{mode}/{connectionMode}/{teamNames}"
private const val TRIVIA_ROUTE_BASE = "trivia"

@Composable
fun GameMasterApp(modifier: Modifier = Modifier) {
    GameMasterTheme {
        val navController = rememberNavController()
        val context = LocalContext.current
        val application = context.applicationContext as android.app.Application

        NavHost(
            navController = navController,
            startDestination = GameMasterDestination.Lobby.route,
            modifier = modifier
        ) {
            // 🏠 Pantalla principal
            composable(GameMasterDestination.Lobby.route) {
                GameMasterHomeScreen(
                    onStartTrivia = { navController.navigate(GameMasterDestination.TriviaSetup.route) },
                    onStartParty = { navController.navigate(GameMasterDestination.Party.route) }
                )
            }

            // ⚙️ Configuración del modo Trivia
            composable(GameMasterDestination.TriviaSetup.route) {
                TriviaSetupScreen(
                    onStartSingleDevice = { mode, teamNames ->
                        navController.navigateToTriviaGame(
                            mode = mode,
                            connectionMode = TriviaConnectionMode.SINGLE_DEVICE,
                            teamNames = teamNames
                        )
                    },
                    onStartHostMode = { mode, teamNames ->
                        navController.navigateToTriviaGame(
                            mode = mode,
                            connectionMode = TriviaConnectionMode.MULTI_DEVICE_HOST,
                            teamNames = teamNames
                        )
                    },
                    onStartTeamJoin = {
                        navController.navigateToTriviaGame(
                            mode = TriviaGameMode.COMPETITIVE,
                            connectionMode = TriviaConnectionMode.MULTI_DEVICE_TEAM,
                            teamNames = emptyList()
                        )
                    }
                )
            }

            // 🎮 Pantalla de juego (un solo dispositivo / host / cliente)
            composable(
                route = TRIVIA_ROUTE_PATTERN,
                arguments = listOf(
                    navArgument("mode") {
                        type = NavType.StringType
                        defaultValue = TriviaGameMode.COMPETITIVE.name.lowercase()
                    },
                    navArgument("connectionMode") {
                        type = NavType.StringType
                        defaultValue = TriviaConnectionMode.SINGLE_DEVICE.name.lowercase()
                    },
                    navArgument("teamNames") {
                        type = NavType.StringType
                        defaultValue = ""
                    }
                )
            ) { backStackEntry ->
                val connectionMode = TriviaConnectionMode.valueOf(
                    backStackEntry.arguments?.getString("connectionMode")?.uppercase()
                        ?: TriviaConnectionMode.SINGLE_DEVICE.name
                )

                when (connectionMode) {
                    // 🧠 Un solo dispositivo
                    TriviaConnectionMode.SINGLE_DEVICE -> {
                        val triviaViewModel: TriviaGameViewModel = viewModel(
                            backStackEntry,
                            factory = TriviaGameViewModelFactory(context, backStackEntry)
                        )
                        TriviaGameScreen(
                            onExitToLobby = {
                                navController.popBackStack(GameMasterDestination.Lobby.route, false)
                            },
                            viewModel = triviaViewModel
                        )
                    }

                    // 🌐 Host multi-dispositivo
                    TriviaConnectionMode.MULTI_DEVICE_HOST -> {
                        val triviaViewModel: TriviaGameViewModel = viewModel(
                            backStackEntry,
                            factory = TriviaGameViewModelFactory(context, backStackEntry)
                        )
                        TriviaHostScreen(
                            viewModel = triviaViewModel,
                            onExit = {
                                navController.popBackStack(GameMasterDestination.Lobby.route, false)
                            }
                        )
                    }

                    // 📱 Cliente (equipo conectado)
                    TriviaConnectionMode.MULTI_DEVICE_TEAM -> {
                        val teamViewModel: TriviaTeamClientViewModel = viewModel(
                            backStackEntry,
                            factory = TriviaTeamClientViewModelFactory(application, backStackEntry)
                        )
                        TriviaTeamClientScreen(
                            viewModel = teamViewModel,
                            onExit = {
                                navController.popBackStack(GameMasterDestination.Lobby.route, false)
                            }
                        )
                    }
                }
            }

            // 🎉 Party Mode
            composable(GameMasterDestination.Party.route) {
                PartyModeScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}

/** Navegación auxiliar **/

private fun NavController.navigateToTriviaGame(
    mode: TriviaGameMode,
    connectionMode: TriviaConnectionMode,
    teamNames: List<String>
) {
    val encodedTeamNames = teamNames.joinToString("|") { it.encodeForRoute() }
    val route = "$TRIVIA_ROUTE_BASE/${mode.routeParam}/${connectionMode.routeParam}/${encodedTeamNames}"
    navigate(route)
}

private val TriviaGameMode.routeParam: String
    get() = name.lowercase()

private val TriviaConnectionMode.routeParam: String
    get() = name.lowercase()

private fun String.encodeForRoute(): String =
    java.net.URLEncoder.encode(this, Charsets.UTF_8.name())
