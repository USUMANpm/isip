package com.focusbuddy.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// ─── Дизайн-система FocusBuddy ────────────────────────────────────────────────
// Основной цвет: мягкий синий #7BA7FF
val FocusBlue = Color(0xFF7BA7FF)
val FocusBlueDark = Color(0xFF4A7DE8)
val FocusBlueLight = Color(0xFFD6E4FF)
val BackgroundLight = Color(0xFFF2F6FF)   // светло-голубой фон
val SurfaceWhite = Color(0xFFFFFFFF)
val TextPrimary = Color(0xFF1E293B)
val TextSecondary = Color(0xFF64748B)

// Акценты приоритетов / достижений
val PriorityHigh = Color(0xFFFF6B6B)
val PriorityMedium = Color(0xFFFFB84D)
val PriorityLow = Color(0xFF51CF89)
val Amber = Color(0xFFFFB020)
val Violet = Color(0xFF9B7BFF)
val Teal = Color(0xFF3FC1C9)

// Тёмная тема
val BackgroundDark = Color(0xFF12172B)
val SurfaceDark = Color(0xFF1C2340)
val TextPrimaryDark = Color(0xFFEAF0FF)
val TextSecondaryDark = Color(0xFF93A1C4)

private val LightColors = lightColorScheme(
    primary = FocusBlue,
    onPrimary = Color.White,
    secondary = FocusBlueDark,
    onSecondary = Color.White,
    tertiary = Violet,
    background = BackgroundLight,
    onBackground = TextPrimary,
    surface = SurfaceWhite,
    onSurface = TextPrimary,
    surfaceVariant = FocusBlueLight,
    onSurfaceVariant = TextSecondary,
    outline = Color(0xFFCBD8F0)
)

private val DarkColors = darkColorScheme(
    primary = FocusBlue,
    onPrimary = Color(0xFF0E1633),
    secondary = FocusBlueLight,
    onSecondary = Color(0xFF0E1633),
    tertiary = Violet,
    background = BackgroundDark,
    onBackground = TextPrimaryDark,
    surface = SurfaceDark,
    onSurface = TextPrimaryDark,
    surfaceVariant = Color(0xFF27304F),
    onSurfaceVariant = TextSecondaryDark,
    outline = Color(0xFF3A466B)
)

@Composable
fun FocusBuddyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = MaterialTheme.typography,
        content = content
    )
}
