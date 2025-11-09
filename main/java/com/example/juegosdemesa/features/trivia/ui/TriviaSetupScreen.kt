@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.juegosdemesa.features.trivia.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.juegosdemesa.features.trivia.model.TriviaConnectionMode
import com.example.juegosdemesa.features.trivia.model.TriviaGameMode
import kotlin.math.max

@Composable
fun TriviaSetupScreen(
    onStartSingleDevice: (TriviaGameMode, List<String>) -> Unit,
    onStartHostMode: (TriviaGameMode, List<String>) -> Unit,
    onStartTeamJoin: () -> Unit
) {
    var selectedGameMode by remember { mutableStateOf(TriviaGameMode.COMPETITIVE) }
    var connectionMode by remember { mutableStateOf(TriviaConnectionMode.SINGLE_DEVICE) }
    var teamCount by remember { mutableStateOf(2) }
    val teamNames = remember { mutableStateListOf("Equipo 1", "Equipo 2") }
    val scrollState = rememberScrollState() // 👈 añadido para permitir scroll

    fun resizeTeamList(target: Int) {
        while (teamNames.size < target) {
            teamNames.add("Equipo ${teamNames.size + 1}")
        }
        while (teamNames.size > target) {
            teamNames.removeAt(teamNames.lastIndex)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState) // 👈 habilita el desplazamiento vertical
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Modo de juego", style = MaterialTheme.typography.titleMedium)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TriviaGameMode.values().forEach { mode ->
                val selected = selectedGameMode == mode
                Card(
                    modifier = Modifier.weight(1f),
                    onClick = {
                        selectedGameMode = mode
                        val minTeams = if (mode == TriviaGameMode.COOPERATIVE) 1 else max(2, teamCount)
                        teamCount = minTeams
                        resizeTeamList(minTeams)
                    }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(mode.label(), style = MaterialTheme.typography.titleMedium)
                        if (selected) {
                            Text("Seleccionado", color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
        }

        Text("Forma de jugar", style = MaterialTheme.typography.titleMedium)
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            ModeOption(
                selected = connectionMode == TriviaConnectionMode.SINGLE_DEVICE,
                title = "Un solo dispositivo",
                description = "Todos los equipos usan el mismo celular para responder.",
                onSelect = { connectionMode = TriviaConnectionMode.SINGLE_DEVICE }
            )
            ModeOption(
                selected = connectionMode == TriviaConnectionMode.MULTI_DEVICE_HOST,
                title = "Varios dispositivos (anfitrión)",
                description = "Este celular será el anfitrión; los equipos se conectan con sus teléfonos.",
                onSelect = { connectionMode = TriviaConnectionMode.MULTI_DEVICE_HOST }
            )
            ModeOption(
                selected = connectionMode == TriviaConnectionMode.MULTI_DEVICE_TEAM,
                title = "Unirse como equipo",
                description = "Este celular se conectará a un anfitrión cercano como equipo.",
                onSelect = { connectionMode = TriviaConnectionMode.MULTI_DEVICE_TEAM }
            )
        }

        if (connectionMode != TriviaConnectionMode.MULTI_DEVICE_TEAM) {
            TeamNameEditor(
                isCooperative = selectedGameMode == TriviaGameMode.COOPERATIVE,
                teamCount = teamCount,
                onTeamCountChanged = { count ->
                    teamCount = count
                    resizeTeamList(count)
                },
                teamNames = teamNames,
                onTeamNameChanged = { index, name ->
                    teamNames[index] = name
                }
            )
        }

        Spacer(modifier = Modifier.height(24.dp)) // 👈 reemplazamos weight por espacio fijo

        val finalNames = sanitizeTeamNames(selectedGameMode, teamNames)

        when (connectionMode) {
            TriviaConnectionMode.SINGLE_DEVICE -> {
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onStartSingleDevice(selectedGameMode, finalNames) }
                ) {
                    Text("Iniciar partida en un dispositivo")
                }
            }

            TriviaConnectionMode.MULTI_DEVICE_HOST -> {
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onStartHostMode(selectedGameMode, finalNames) }
                ) {
                    Text("Convertir este dispositivo en líder")
                }
            }

            TriviaConnectionMode.MULTI_DEVICE_TEAM -> {
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onStartTeamJoin
                ) {
                    Text("Buscar anfitrión y unirse como equipo")
                }
            }
        }
    }
}

@Composable
private fun ModeOption(
    selected: Boolean,
    title: String,
    description: String,
    onSelect: () -> Unit
) {
    Card(onClick = onSelect) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            RadioButton(selected = selected, onClick = onSelect)
            Column {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(description, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
private fun TeamNameEditor(
    isCooperative: Boolean,
    teamCount: Int,
    onTeamCountChanged: (Int) -> Unit,
    teamNames: List<String>,
    onTeamNameChanged: (Int, String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (!isCooperative) {
            var expanded by remember { mutableStateOf(false) }

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth(),
                    readOnly = true,
                    value = "$teamCount equipos",
                    onValueChange = {},
                    label = { Text("Cantidad de equipos") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) }
                )
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    (2..6).forEach { count ->
                        DropdownMenuItem(
                            text = { Text("$count equipos") },
                            onClick = {
                                expanded = false
                                onTeamCountChanged(count)
                            }
                        )
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                (2..6).forEach { count ->
                    TextButton(onClick = { onTeamCountChanged(count) }) {
                        Text("$count")
                    }
                }
            }
        }

        teamNames.forEachIndexed { index, name ->
            OutlinedTextField(
                value = name,
                onValueChange = { onTeamNameChanged(index, it) },
                label = { Text("Nombre del equipo ${index + 1}") },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

private fun TriviaGameMode.label(): String =
    when (this) {
        TriviaGameMode.COMPETITIVE -> "Competitivo"
        TriviaGameMode.COOPERATIVE -> "Cooperativo"
        else -> name.replace('_', ' ').lowercase().replaceFirstChar { it.uppercase() }
    }

private fun sanitizeTeamNames(
    mode: TriviaGameMode,
    teamNames: List<String>
): List<String> {
    return if (mode == TriviaGameMode.COOPERATIVE) {
        listOf(teamNames.firstOrNull().orEmpty().ifBlank { "Equipo Único" })
    } else {
        teamNames.mapIndexed { index, raw ->
            raw.ifBlank { "Equipo ${index + 1}" }
        }
    }
}
