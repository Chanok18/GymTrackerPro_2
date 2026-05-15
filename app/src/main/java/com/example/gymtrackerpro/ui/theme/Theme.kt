package com.example.gymtrackerpro.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = GymPrimary,
    onPrimary = GymOnPrimary,
    primaryContainer = GymPrimaryContainer,
    onPrimaryContainer = GymOnPrimaryContainer,
    secondary = GymSecondary,
    onSecondary = GymOnSecondary,
    background = GymBackground,
    surface = GymSurface,
    onSurface = GymOnSurface,
    surfaceVariant = GymSurfaceVariant,
    onSurfaceVariant = GymOnSurfaceVariant,
    error = GymError
)

private val DarkColorScheme = darkColorScheme(
    primary = GymPrimaryDark,           // Azul suave
    onPrimary = GymOnPrimaryDark,
    primaryContainer = GymPrimaryContainerDark,
    onPrimaryContainer = GymOnPrimaryContainerDark,
    background = GymBackgroundDark,     // Negro mate
    surface = GymSurfaceDark,           // Gris oscuro para tarjetas
    onSurface = GymOnSurfaceDark,       // Texto claro
    onSurfaceVariant = GymOnSurfaceVariantDark,
    error = GymError
)

@Composable
fun GymTrackerProTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Ajustamos la barra de estado para que combine con el azul
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = GymShapes,
        content = content
    )
}
