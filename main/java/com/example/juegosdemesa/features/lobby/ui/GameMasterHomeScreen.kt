package com.example.juegosdemesa.features.lobby.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.juegosdemesa.ui.theme.GameMasterTheme
import com.example.juegosdemesa.R

@Composable
fun GameMasterHomeScreen(
    onStartTrivia: () -> Unit,
    onStartParty: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 32.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Opcional: agrega un recurso gráfico en res/drawable si ya tienes uno
        // Image(
        //     painter = painterResource(id = R.drawable.ic_gamemaster_logo),
        //     contentDescription = null
        // )

        Text(
            text = "¡Bienvenido a GameMaster!",
            style = MaterialTheme.typography.headlineLarge.copy(
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            ),
            textAlign = TextAlign.Center
        )

        Text(
            text = "Convierte tu reunión en una aventura con juegos listos para jugar. ¿Qué modo elegimos hoy?",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onStartTrivia,
            modifier = Modifier.wrapContentWidth()
        ) {
            Text("Trivia por equipos")
        }

        Button(
            onClick = onStartParty,
            modifier = Modifier.wrapContentWidth()
        ) {
            Text("Juegos de fiesta")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun GameMasterHomeScreenPreview() {
    GameMasterTheme {
        GameMasterHomeScreen(
            onStartTrivia = {},
            onStartParty = {}
        )
    }
}