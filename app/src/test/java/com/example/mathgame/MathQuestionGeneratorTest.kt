package com.example.mathgame

import com.example.mathgame.data.MathQuestionGenerator
import com.example.mathgame.model.Difficulty
import com.example.mathgame.model.MathOperation
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class MathQuestionGeneratorTest {

    @Test
    fun testAdditionQuestionCorrectness() {
        for (i in 0 until 100) {
            val q = MathQuestionGenerator.generateQuestion(
                MathOperation.ADDITION,
                Difficulty.MEDIUM,
                Random(i)
            )
            assertEquals(q.operand1 + q.operand2, q.correctAnswer)
            assertEquals(4, q.options.size)
            assertEquals(4, q.options.toSet().size)
            assertTrue(q.options.contains(q.correctAnswer))
        }
    }

    @Test
    fun testSubtractionQuestionCorrectness() {
        for (i in 0 until 100) {
            val q = MathQuestionGenerator.generateQuestion(
                MathOperation.SUBTRACTION,
                Difficulty.MEDIUM,
                Random(i)
            )
            assertEquals(q.operand1 - q.operand2, q.correctAnswer)
            assertTrue(q.correctAnswer >= 0)
            assertEquals(4, q.options.size)
            assertEquals(4, q.options.toSet().size)
            assertTrue(q.options.contains(q.correctAnswer))
        }
    }

    @Test
    fun testMultiplicationQuestionCorrectness() {
        for (i in 0 until 100) {
            val q = MathQuestionGenerator.generateQuestion(
                MathOperation.MULTIPLICATION,
                Difficulty.MEDIUM,
                Random(i)
            )
            assertEquals(q.operand1 * q.operand2, q.correctAnswer)
            assertEquals(4, q.options.size)
            assertEquals(4, q.options.toSet().size)
            assertTrue(q.options.contains(q.correctAnswer))
        }
    }

    @Test
    fun testDivisionQuestionCorrectness() {
        for (i in 0 until 100) {
            val q = MathQuestionGenerator.generateQuestion(
                MathOperation.DIVISION,
                Difficulty.HARD,
                Random(i)
            )
            assertTrue(q.operand2 > 0)
            assertEquals(0, q.operand1 % q.operand2)
            assertEquals(q.operand1 / q.operand2, q.correctAnswer)
            assertEquals(4, q.options.size)
            assertEquals(4, q.options.toSet().size)
            assertTrue(q.options.contains(q.correctAnswer))
        }
    }

    @Test
    fun testMixedModeCorrectness() {
        for (i in 0 until 200) {
            val q = MathQuestionGenerator.generateQuestion(
                MathOperation.MIXED,
                Difficulty.EASY,
                Random(i)
            )
            when (q.operation) {
                MathOperation.ADDITION -> assertEquals(q.operand1 + q.operand2, q.correctAnswer)
                MathOperation.SUBTRACTION -> assertEquals(q.operand1 - q.operand2, q.correctAnswer)
                MathOperation.MULTIPLICATION -> assertEquals(q.operand1 * q.operand2, q.correctAnswer)
                MathOperation.DIVISION -> {
                    assertEquals(0, q.operand1 % q.operand2)
                    assertEquals(q.operand1 / q.operand2, q.correctAnswer)
                }
                MathOperation.MIXED -> error("Individual question operation cannot be MIXED")
            }
            assertEquals(4, q.options.size)
            assertEquals(4, q.options.toSet().size)
            assertTrue(q.options.contains(q.correctAnswer))
        }
    }
}
