package com.example.mathgame.model

data class MathQuestion(
    val operand1: Int,
    val operand2: Int,
    val operation: MathOperation,
    val correctAnswer: Int,
    val options: List<Int>
) {
    val equationText: String
        get() = "$operand1 ${operation.symbol} $operand2"
}
