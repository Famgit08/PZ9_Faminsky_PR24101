package com.example.pz9_faminsky_pr24101

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pz9_faminsky_pr24101.ui.theme.PZ9_Faminsky_PR24101Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PZ9_Faminsky_PR24101Theme(
                colorScheme = darkColorScheme(
                    background = Color(0xFF1C1C1E),
                    surface = Color(0xFF2C2C2E),
                    primary = Color(0xFFFF9F0A),
                    onBackground = Color.White,
                    onSurface = Color.White
                )
            ) {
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

    val buttons = listOf(
        listOf("C", "%", "⌫", "/"),
        listOf("7", "8", "9", "*"),
        listOf("4", "5", "6", "-"),
        listOf("1", "2", "3", "+"),
        listOf("0", ".", "=")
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
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 32.dp, bottom = 16.dp),
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = expression.ifEmpty { "0" },
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Light
                ),
                textAlign = TextAlign.End,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = result,
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Medium
                ),
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.End
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            buttons.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    row.forEach { label ->
                        CalculatorButton(
                            label = label,
                            modifier = Modifier.weight(if (label == "0") 2f else 1f),
                            onClick = { onButtonClick(label) }
                        )
                    }
                    if (row.size == 3) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
fun CalculatorButton(
    label: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val isOperator = label in listOf("+", "-", "*", "/", "=", "%")
    val isClear = label == "C" || label == "⌫"
    val bgColor = when {
        isOperator -> Color(0xFFFF9F0A)
        isClear -> Color(0xFF505050)
        else -> Color(0xFF333333)
    }
    val textColor = Color.White

    Button(
        onClick = onClick,
        modifier = modifier.height(72.dp),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = bgColor,
            contentColor = textColor
        ),
        contentPadding = PaddingValues(0.dp)
    ) {
        Text(
            text = label,
            fontSize = 26.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

private fun evaluateExpression(expr: String): String {
    val clean = expr.trim()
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

    return if (value % 1.0 == 0.0) value.toLong().toString() else value.toString()
}
@Preview(showBackground = true, backgroundColor = 0xFF1C1C1E)
@Composable
fun CalculatorPreview() {
    PZ9_Faminsky_PR24101Theme {
        CalculatorScreen()
    }
}