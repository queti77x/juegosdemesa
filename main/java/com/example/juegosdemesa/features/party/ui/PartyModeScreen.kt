package com.example.juegosdemesa.features.party.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.juegosdemesa.ui.theme.GameMasterTheme

@Composable
fun PartyModeScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Juegos de fiesta",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "Aquí habrá desafíos, mímica y risas a raudales (en breve).",
            style = MaterialTheme.typography.bodyLarge
        )
        Button(onClick = onBack) {
            Text("Volver al lobby")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PartyModeScreenPreview() {
    GameMasterTheme {
        PartyModeScreen(onBack = {})
    }
}