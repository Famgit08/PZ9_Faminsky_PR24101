package com.example.pz9_faminsky_pr24101

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.clickable
import com.example.pz9_faminsky_pr24101.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PZ9_Faminsky_PR24101Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CalculatorScreen()
                }
            }
        }
    }
}

@Composable
fun CalculatorScreen(modifier: Modifier = Modifier) {
    var expression by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var memory by remember { mutableStateOf(0.0) }

    val memoryButtons = listOf("mc", "m+", "m-", "mr")

    // Каждая строка — 4 колонки, последняя колонка справа
    val rows = listOf(
        listOf("C", "÷", "×", "⌫"),
        listOf("7", "8", "9", "−"),
        listOf("4", "5", "6", "+"),
        listOf("1", "2", "3"),
        listOf("%", "0", ",")
    )

    fun onButtonClick(token: String) {
        when (token) {
            "C" -> {
                expression = ""
                result = ""
            }
            "⌫" -> {
                if (expression.isNotEmpty()) {
                    expression = expression.dropLast(1)
                }
            }
            "=" -> {
                if (expression.isBlank()) {
                    result = "Ошибка"
                } else {
                    result = evaluateExpression(expression)
                }
            }
            "%" -> {
                val value = expression.toDoubleOrNull()
                if (value != null) {
                    expression = (value / 100.0).toString()
                } else {
                    result = "Ошибка"
                }
            }
            "," -> {
                if (!expression.contains(".")) {
                    expression += "."
                }
            }
            "mc" -> memory = 0.0
            "m+" -> expression.toDoubleOrNull()?.let { memory += it }
            "m-" -> expression.toDoubleOrNull()?.let { memory -= it }
            "mr" -> if (memory != 0.0) expression += formatNumber(memory)
            else -> {
                if (expression.length < 20) {
                    expression += token
                }
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Display
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.Bottom
        ) {
            Text(
                text = expression.ifEmpty { "0" },
                style = MaterialTheme.typography.headlineLarge,
                textAlign = TextAlign.End,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = result,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.End
            )
        }

        // Memory row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            memoryButtons.forEach { label ->
                CalculatorCell(
                    label = label,
                    modifier = Modifier.weight(1f),
                    textColor = CalcMemoryText,
                    fontSize = 22.sp,
                    onClick = { onButtonClick(label) }
                )
            }
        }

        // Main keypad
        Column(modifier = Modifier.fillMaxWidth()) {
            // Rows 1-3: 4 columns
            rows.take(3).forEach { row ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(72.dp)
                ) {
                    row.forEach { label ->
                        val isOperator = label in listOf("+", "−", "×", "÷")
                        val isClear = label == "C" || label == "⌫"
                        val textColor = if (isOperator || isClear) CalcAccent else CalcText
                        CalculatorCell(
                            label = label,
                            modifier = Modifier.weight(1f),
                            textColor = textColor,
                            fontSize = 26.sp,
                            onClick = { onButtonClick(label) }
                        )
                    }
                }
            }

            // Rows 4-5 with equals spanning two rows
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(144.dp)
            ) {
                // Left 3 columns for rows 4 and 5
                Column(modifier = Modifier.weight(3f)) {
                    // Row 4: 1, 2, 3
                    Row(modifier = Modifier.fillMaxWidth().weight(1f)) {
                        listOf("1", "2", "3").forEach { label ->
                            CalculatorCell(
                                label = label,
                                modifier = Modifier.weight(1f),
                                textColor = CalcText,
                                fontSize = 26.sp,
                                onClick = { onButtonClick(label) }
                            )
                        }
                    }
                    // Row 5: %, 0, ,
                    Row(modifier = Modifier.fillMaxWidth().weight(1f)) {
                        listOf("%", "0", ",").forEach { label ->
                            CalculatorCell(
                                label = label,
                                modifier = Modifier.weight(1f),
                                textColor = CalcText,
                                fontSize = 26.sp,
                                onClick = { onButtonClick(label) }
                            )
                        }
                    }
                }
                // Equals button
                CalculatorCell(
                    label = "=",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    textColor = CalcEqualsText,
                    fontSize = 32.sp,
                    backgroundColor = CalcAccent,
                    onClick = { onButtonClick("=") }
                )
            }
        }
    }
}

@Composable
fun CalculatorCell(
    label: String,
    modifier: Modifier = Modifier,
    textColor: Color = CalcText,
    fontSize: androidx.compose.ui.unit.TextUnit = 26.sp,
    backgroundColor: Color = CalcButtonBackground,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .border(BorderStroke(0.5.dp, CalcBorder))
            .background(backgroundColor)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = textColor,
            fontSize = fontSize,
            fontWeight = FontWeight.Normal
        )
    }
}

private fun formatNumber(value: Double): String =
    if (value % 1.0 == 0.0) value.toLong().toString() else value.toString()

private fun evaluateExpression(expr: String): String {
    val clean = expr
        .replace("×", "*")
        .replace("÷", "/")
        .replace("−", "-")
        .trim()
    if (clean.isEmpty()) return "Ошибка"

    val ops = listOf("+", "-", "*", "/")
    val op = ops.firstOrNull { clean.indexOf(it, startIndex = 1) > 0 }
        ?: return "Некорректное выражение"

    val opIndex = clean.indexOf(op, startIndex = 1)
    val left = clean.substring(0, opIndex).toDoubleOrNull()
    val right = clean.substring(opIndex + 1).toDoubleOrNull()

    if (left == null || right == null) return "Некорректное выражение"

    val value = when (op) {
        "+" -> left + right
        "-" -> left - right
        "*" -> left * right
        "/" -> if (right == 0.0) return "На 0 нельзя" else left / right
        else -> return "Ошибка"
    }

    return formatNumber(value)
}

@Preview(showBackground = true, backgroundColor = 0xFFF2F2F2)
@Composable
fun CalculatorPreview() {
    PZ9_Faminsky_PR24101Theme {
        CalculatorScreen()
    }
}