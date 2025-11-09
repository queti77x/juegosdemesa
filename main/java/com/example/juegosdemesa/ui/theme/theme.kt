package com.example.juegosdemesa.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = PurplePrimary,
    onPrimary = BackgroundLight,
    secondary = OrangeAccent,
    background = BackgroundLight,
    surface = BackgroundLight,
    onSurface = TextPrimary
)

private val DarkColors = darkColorScheme(
    primary = PurplePrimary,
    onPrimary = BackgroundLight,
    secondary = OrangeAccent,
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    onSurface = Color(0xFFECECF1)
)

@Composable
fun GameMasterTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}