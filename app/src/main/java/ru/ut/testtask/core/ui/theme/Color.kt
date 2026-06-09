package ru.ut.testtask.core.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

internal val LocalColors = staticCompositionLocalOf<AppColors> {
    error("No colors provided")
}

@Immutable
data class AppColors(
    val primary: Color,
    val primaryPressed: Color,

    val background: Color,

    val textPrimary: Color,
    val textSecondary: Color,
    val textHint: Color,

    val inputBackground: Color,

    val divider: Color,

    val pinIcon: Color,

    val white: Color,

    val shimmer: Color,
)

val appColors = AppColors(
    primary = Color(0xFF804AFF),
    primaryPressed = Color(0xFF683BD3),

    background = Color(0xFFFFFFFF),

    textPrimary = Color(0xFF25222B),
    textSecondary = Color(0xFF777381),
    textHint = Color(0xFFA5A2AB),

    inputBackground = Color(0xFFF6F6F7),

    divider = Color(0xFFF0EEF3),

    pinIcon = Color(0xFF777381),

    white = Color(0xFFFFFFFF),

    shimmer = Color(0xFFA5A2AB),
)