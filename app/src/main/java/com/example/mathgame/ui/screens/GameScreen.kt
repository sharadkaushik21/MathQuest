package com.example.mathgame.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mathgame.model.GameState
import com.example.mathgame.model.InputMethod
import com.example.mathgame.ui.components.ConfettiEffect
import com.example.mathgame.ui.components.KeypadInput
import com.example.mathgame.ui.components.MultipleChoiceOptions
import com.example.mathgame.ui.components.QuestionCard
import com.example.mathgame.ui.components.ScoreBoard
import com.example.mathgame.ui.components.TopGameBar

@Composable
fun GameScreen(
    gameState: GameState,
    onBackToHome: () -> Unit,
    onToggleSound: () -> Unit,
    onToggleVibration: () -> Unit,
    onSelectMultipleChoiceOption: (Int) -> Unit,
    onNumpadDigit: (String) -> Unit,
    onNumpadBackspace: () -> Unit,
    onNumpadClear: () -> Unit,
    onNumpadSubmit: () -> Unit,
    onDismissCelebration: () -> Unit,
    onRestartGame: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top Section: Top Bar & Scoreboard
            Column {
                TopGameBar(
                    operation = gameState.operation,
                    difficulty = gameState.difficulty,
                    soundEnabled = gameState.soundEnabled,
                    vibrationEnabled = gameState.vibrationEnabled,
                    onBackClick = onBackToHome,
                    onToggleSound = onToggleSound,
                    onToggleVibration = onToggleVibration
                )

                Spacer(modifier = Modifier.height(10.dp))

                ScoreBoard(
                    score = gameState.score,
                    streak = gameState.streak,
                    bestStreak = gameState.bestStreak,
                    gameMode = gameState.gameMode,
                    timeRemainingSeconds = gameState.timeRemainingSeconds
                )
            }

            // Middle Section: Question Card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 14.dp)
            ) {
                QuestionCard(
                    question = gameState.currentQuestion,
                    feedbackStatus = gameState.feedbackStatus,
                    inputMethod = gameState.inputMethod,
                    userEnteredText = gameState.userEnteredText
                )
            }

            // Bottom Section: Input controls (Multiple Choice OR Numpad)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            ) {
                if (gameState.inputMethod == InputMethod.MULTIPLE_CHOICE) {
                    MultipleChoiceOptions(
                        options = gameState.currentQuestion.options,
                        correctAnswer = gameState.currentQuestion.correctAnswer,
                        selectedIndex = gameState.selectedOptionIndex,
                        feedbackStatus = gameState.feedbackStatus,
                        onSelectOption = onSelectMultipleChoiceOption
                    )
                } else {
                    KeypadInput(
                        onDigit = onNumpadDigit,
                        onBackspace = onNumpadBackspace,
                        onClear = onNumpadClear,
                        onSubmit = onNumpadSubmit,
                        canSubmit = gameState.userEnteredText.isNotEmpty()
                    )
                }
            }
        }

        // Confetti celebration overlay on milestone streaks
        if (gameState.showCelebration) {
            ConfettiEffect(
                onFinished = onDismissCelebration
            )
        }

        // Game Over dialog for Time Attack mode
        if (gameState.isGameOver) {
            GameOverDialog(
                state = gameState,
                onPlayAgain = onRestartGame,
                onHome = onBackToHome
            )
        }
    }
}
