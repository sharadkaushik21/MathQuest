package com.example.mathgame.model

enum class InputMethod {
    MULTIPLE_CHOICE,
    NUMPAD
}

enum class GameMode {
    PRACTICE,
    TIME_ATTACK
}

enum class FeedbackStatus {
    IDLE,
    CORRECT,
    WRONG
}

data class GameState(
    val currentQuestion: MathQuestion,
    val score: Int = 0,
    val streak: Int = 0,
    val bestStreak: Int = 0,
    val totalAnswered: Int = 0,
    val totalCorrect: Int = 0,
    val operation: MathOperation = MathOperation.ADDITION,
    val difficulty: Difficulty = Difficulty.EASY,
    val inputMethod: InputMethod = InputMethod.MULTIPLE_CHOICE,
    val gameMode: GameMode = GameMode.PRACTICE,
    val timeRemainingSeconds: Int = 60,
    val isGameOver: Boolean = false,
    val userEnteredText: String = "",
    val feedbackStatus: FeedbackStatus = FeedbackStatus.IDLE,
    val selectedOptionIndex: Int? = null,
    val soundEnabled: Boolean = true,
    val vibrationEnabled: Boolean = true,
    val showCelebration: Boolean = false
) {
    val accuracy: Float
        get() = if (totalAnswered == 0) 100f else (totalCorrect.toFloat() / totalAnswered * 100f)
}
