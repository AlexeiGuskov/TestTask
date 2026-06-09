package ru.ut.testtask.core.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

internal val LocalTypography = staticCompositionLocalOf<AppTypography> {
    error("No typography provided")
}

@Immutable
data class AppTypography(

    val screenTitle: TextStyle,

    val input: TextStyle,
    val inputHint: TextStyle,

    val button: TextStyle,

    val body: TextStyle,

    val label: TextStyle,
)

val appTypography = AppTypography(

    screenTitle = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 24.sp,
        color = Color(0xFF25222B)
    ),

    input = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        color = Color(0xFF25222B)
    ),

    inputHint = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        color = Color(0xFFA5A2AB)
    ),

    button = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        color = Color.White
    ),

    body = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        color = Color(0xFF25222B)
    ),

    label = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        color = Color(0xFF25222B)
    ),
)