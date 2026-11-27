package com.example.myr.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ThemeClair = lightColorScheme(
    primary = Jaune,
    onPrimary = Color.Black,
    secondary = Corail,
    onSecondary = Color.White,
    background = FondClair,
    onBackground = TexteClair,
    surface = SurfaceClaire,
    onSurface = TexteClair,
    surfaceVariant = PastilleClaire,
    onSurfaceVariant = TexteSecondaireClair
)

private val ThemeSombre = darkColorScheme(
    primary = Jaune,
    onPrimary = Color.Black,
    secondary = Corail,
    onSecondary = Color.White,
    background = FondSombre,
    onBackground = TexteSombre,
    surface = SurfaceSombre,
    onSurface = TexteSombre,
    surfaceVariant = PastilleSombre,
    onSurfaceVariant = TexteSecondaireSombre
)

@Composable
fun MyrTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) ThemeSombre else ThemeClair,
        typography = Typographie,
        shapes = Formes,
        content = content
    )
}