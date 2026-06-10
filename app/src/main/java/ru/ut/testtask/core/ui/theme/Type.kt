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

    val largeTitle: TextStyle,
    val screenTitle: TextStyle,

    val input: TextStyle,
    val inputHint: TextStyle,

    val button: TextStyle,

    val body: TextStyle,
    val bodyRegular: TextStyle,
    val bodySecondary: TextStyle,

    val label: TextStyle,
)

fun getAppTypography(colors: AppColors) = AppTypography(
    largeTitle = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 23.sp,
        lineHeight = 26.sp,
        color = colors.textPrimary
    ),

    screenTitle = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 24.sp,
        color = colors.textPrimary
    ),

    input = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        color = colors.textPrimary
    ),

    inputHint = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        color = colors.textHint
    ),

    button = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        color = colors.white
    ),

    body = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        color = colors.textPrimary
    ),

    bodyRegular = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        color = colors.textPrimary
    ),

    bodySecondary = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        color = colors.textSecondary
    ),

    label = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        color = colors.textPrimary
    ),
)