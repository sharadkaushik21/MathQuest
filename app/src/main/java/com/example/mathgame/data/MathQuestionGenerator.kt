package com.example.mathgame.data

import com.example.mathgame.model.Difficulty
import com.example.mathgame.model.MathOperation
import com.example.mathgame.model.MathQuestion
import kotlin.random.Random

object MathQuestionGenerator {

    private val supportedOperations = listOf(
        MathOperation.ADDITION,
        MathOperation.SUBTRACTION,
        MathOperation.MULTIPLICATION,
        MathOperation.DIVISION
    )

    fun generateQuestion(
        operationPreference: MathOperation,
        difficulty: Difficulty,
        random: Random = Random.Default
    ): MathQuestion {
        val op = if (operationPreference == MathOperation.MIXED) {
            supportedOperations.random(random)
        } else {
            operationPreference
        }

        var op1: Int
        var op2: Int
        val answer: Int

        when (op) {
            MathOperation.ADDITION -> {
                when (difficulty) {
                    Difficulty.EASY -> {
                        op1 = random.nextInt(1, 21)
                        op2 = random.nextInt(1, 21)
                    }
                    Difficulty.MEDIUM -> {
                        op1 = random.nextInt(10, 100)
                        op2 = random.nextInt(10, 100)
                    }
                    Difficulty.HARD -> {
                        op1 = random.nextInt(50, 501)
                        op2 = random.nextInt(50, 501)
                    }
                }
                answer = op1 + op2
            }

            MathOperation.SUBTRACTION -> {
                when (difficulty) {
                    Difficulty.EASY -> {
                        val a = random.nextInt(2, 25)
                        val b = random.nextInt(1, a)
                        op1 = a
                        op2 = b
                    }
                    Difficulty.MEDIUM -> {
                        val a = random.nextInt(25, 150)
                        val b = random.nextInt(10, a)
                        op1 = a
                        op2 = b
                    }
                    Difficulty.HARD -> {
                        val a = random.nextInt(60, 501)
                        val b = random.nextInt(20, a)
                        op1 = a
                        op2 = b
                    }
                }
                answer = op1 - op2
            }

            MathOperation.MULTIPLICATION -> {
                when (difficulty) {
                    Difficulty.EASY -> {
                        op1 = random.nextInt(1, 11)
                        op2 = random.nextInt(1, 11)
                    }
                    Difficulty.MEDIUM -> {
                        op1 = random.nextInt(2, 16)
                        op2 = random.nextInt(2, 13)
                    }
                    Difficulty.HARD -> {
                        op1 = random.nextInt(6, 31)
                        op2 = random.nextInt(6, 26)
                    }
                }
                answer = op1 * op2
            }

            MathOperation.DIVISION -> {
                val quotient: Int
                val divisor: Int
                when (difficulty) {
                    Difficulty.EASY -> {
                        divisor = random.nextInt(2, 11)
                        quotient = random.nextInt(1, 11)
                    }
                    Difficulty.MEDIUM -> {
                        divisor = random.nextInt(2, 13)
                        quotient = random.nextInt(2, 16)
                    }
                    Difficulty.HARD -> {
                        divisor = random.nextInt(3, 26)
                        quotient = random.nextInt(5, 31)
                    }
                }
                op1 = divisor * quotient
                op2 = divisor
                answer = quotient
            }

            MathOperation.MIXED -> {
                // Handled above
                op1 = 1
                op2 = 1
                answer = 2
            }
        }

        val options = generateDistractors(answer, random)

        return MathQuestion(
            operand1 = op1,
            operand2 = op2,
            operation = op,
            correctAnswer = answer,
            options = options
        )
    }

    private fun generateDistractors(correctAnswer: Int, random: Random): List<Int> {
        val distractors = mutableSetOf(correctAnswer)

        val potentialDeltas = listOf(-1, 1, -2, 2, -10, 10, -5, 5, -3, 3, 4, -4)
        for (delta in potentialDeltas.shuffled(random)) {
            val candidate = correctAnswer + delta
            if (candidate >= 0 && candidate != correctAnswer) {
                distractors.add(candidate)
            }
            if (distractors.size == 4) break
        }

        var multiplier = 1
        while (distractors.size < 4) {
            val offset = random.nextInt(1, 15) * (if (random.nextBoolean()) 1 else -1) * multiplier
            val candidate = correctAnswer + offset
            if (candidate >= 0 && candidate != correctAnswer) {
                distractors.add(candidate)
            }
            multiplier++
        }

        return distractors.toList().shuffled(random)
    }
}
