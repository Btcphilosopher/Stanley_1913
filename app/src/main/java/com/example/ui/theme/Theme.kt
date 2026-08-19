package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = StanleyCharcoal,
    onPrimary = StanleyCream,
    primaryContainer = StanleyWarmBeige,
    onPrimaryContainer = StanleyCharcoal,
    secondary = StanleyDeepGreen,
    onSecondary = Color.White,
    secondaryContainer = StanleyWarmBeige,
    onSecondaryContainer = StanleyDeepGreen,
    tertiary = StanleyRoseQuartz,
    onTertiary = StanleyCharcoal,
    background = StanleyCream,
    onBackground = StanleyCharcoal,
    surface = StanleyOffWhite,
    onSurface = StanleyCharcoal,
    surfaceVariant = StanleyWarmBeige,
    onSurfaceVariant = StanleyCharcoal,
    outline = StanleySteel
)

private val DarkColorScheme = darkColorScheme(
    primary = StanleyCream,
    onPrimary = StanleyCharcoal,
    primaryContainer = StanleyCharcoal,
    onPrimaryContainer = StanleyCream,
    secondary = StanleyRoseQuartz,
    onSecondary = StanleyCharcoal,
    tertiary = StanleySeafoam,
    background = StanleyBlack,
    onBackground = StanleyCream,
    surface = StanleyCharcoal,
    onSurface = StanleyCream,
    surfaceVariant = StanleyCharcoal,
    onSurfaceVariant = StanleySteel,
    outline = StanleySteel
)

@Composable
fun StanleyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
