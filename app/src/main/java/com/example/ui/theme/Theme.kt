package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val HighDensityColorScheme = lightColorScheme(
    primary = HighDensityPrimary,
    onPrimary = Color.White,
    primaryContainer = HighDensityPrimaryContainer,
    onPrimaryContainer = HighDensityOnPrimaryContainer,
    secondary = HighDensityTeal,
    onSecondary = Color.White,
    secondaryContainer = HighDensityTealContainer,
    onSecondaryContainer = Color(0xFF002020),
    tertiary = HighDensityCoral,
    onTertiary = Color.White,
    tertiaryContainer = HighDensityCoralContainer,
    onTertiaryContainer = Color(0xFF410002),
    background = HighDensityBg,
    onBackground = TextPrimary,
    surface = HighDensityCardBg,
    onSurface = TextPrimary,
    surfaceVariant = HighDensityHeaderBg,
    onSurfaceVariant = TextSecondary,
    outline = HighDensityBorder
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = false, // Enforce light-palette High Density style per spec
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = HighDensityColorScheme,
        typography = Typography,
        content = content
    )
}
