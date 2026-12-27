package com.insiter.app.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Navy = Color(0xFF0B2A4A)
val BrandBlue = Color(0xFF1565C0)
val BrandOrange = Color(0xFFF57C00)

private val LightColors = lightColorScheme(
    primary = Navy,
    onPrimary = Color.White,
    secondary = BrandOrange,
    onSecondary = Color.White,
    tertiary = BrandBlue,
    background = Color(0xFFF7F9FC),
    onBackground = Color(0xFF12212F),
    surface = Color.White,
    onSurface = Color(0xFF12212F),
    surfaceVariant = Color(0xFFE3EAF2),
    onSurfaceVariant = Color(0xFF44586B)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF9CC4EE),
    onPrimary = Navy,
    secondary = Color(0xFFFFB74D),
    onSecondary = Color(0xFF3E2723),
    tertiary = Color(0xFF90CAF9),
    background = Color(0xFF0D1620),
    onBackground = Color(0xFFE6EEF6),
    surface = Color(0xFF16232F),
    onSurface = Color(0xFFE6EEF6),
    surfaceVariant = Color(0xFF22364A),
    onSurfaceVariant = Color(0xFFB9C9D8)
)

/** Dark / Light / System is resolved by the caller from saved settings. */
@Composable
fun InSitErTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}
