package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val MilanYtDarkColorScheme = darkColorScheme(
    primary = YtRed,
    onPrimary = TextOnRed,
    primaryContainer = YtRedDark,
    onPrimaryContainer = Color.White,
    secondary = GoldAccent,
    onSecondary = StudioBlack,
    secondaryContainer = StudioCardElevated,
    onSecondaryContainer = GoldGlow,
    tertiary = AiCyan,
    onTertiary = StudioBlack,
    tertiaryContainer = StudioCardElevated,
    onTertiaryContainer = AiCyan,
    background = StudioDarkBg,
    onBackground = TextPrimary,
    surface = StudioCardBg,
    onSurface = TextPrimary,
    surfaceVariant = StudioCardElevated,
    onSurfaceVariant = TextSecondary,
    outline = StudioBorder,
    outlineVariant = StudioBorderLight,
    error = ErrorRed,
    onError = Color.White
)

@Composable
fun MilanYtTheme(
    darkTheme: Boolean = true, // Default to professional studio dark dashboard
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = MilanYtDarkColorScheme,
        typography = Typography,
        content = content
    )
}
