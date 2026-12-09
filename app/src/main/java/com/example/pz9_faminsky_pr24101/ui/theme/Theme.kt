package com.example.pz9_faminsky_pr24101.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable

private val CalculatorLightColorScheme = lightColorScheme(
    primary = CalcAccent,
    onPrimary = CalcEqualsText,
    background = CalcBackground,
    onBackground = CalcText,
    surface = CalcButtonBackground,
    onSurface = CalcText,
    outline = CalcBorder
)

@Composable
fun PZ9_Faminsky_PR24101Theme(
    colorScheme: ColorScheme = CalculatorLightColorScheme,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = colorScheme,
        typography = CalculatorTypography,
        content = content
    )
}