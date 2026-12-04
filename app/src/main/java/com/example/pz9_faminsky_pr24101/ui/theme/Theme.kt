package com.example.pz9_faminsky_pr24101.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable

private val CalculatorDarkColorScheme = darkColorScheme(
    primary = CalculatorOrange,
    onPrimary = CalculatorText,
    background = CalculatorBackground,
    onBackground = CalculatorText,
    surface = CalculatorSurface,
    onSurface = CalculatorText
)

@Composable
fun PZ9_Faminsky_PR24101Theme(
    colorScheme: ColorScheme = CalculatorDarkColorScheme,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = colorScheme,
        typography = CalculatorTypography,
        content = content
    )
}