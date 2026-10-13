package com.example.mathgame.model

enum class MathOperation(
    val symbol: String,
    val title: String,
    val description: String
) {
    ADDITION("+", "Addition", "Practice adding numbers"),
    SUBTRACTION("-", "Subtraction", "Practice subtracting numbers"),
    MULTIPLICATION("×", "Multiplication", "Practice multiplying numbers"),
    DIVISION("÷", "Division", "Practice dividing numbers evenly"),
    MIXED("🎲", "Mixed Challenge", "All four operations randomized")
}
