package com.example.multi_screen_nav_compose.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val AppColorScheme = lightColorScheme(
    primary          = Indigo700,
    onPrimary        = CardSurface,
    primaryContainer = Indigo50,
    onPrimaryContainer = Indigo700,
    background       = AppBackground,
    onBackground     = TextPrimary,
    surface          = CardSurface,
    onSurface        = TextPrimary,
    onSurfaceVariant = TextSecondary,
    secondary        = ProfileEnd,
    tertiary         = SettingsEnd,
    outline          = Divider,
)

@Composable
fun MultiscreennavcomposeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = Typography,
        content = content
    )
}
