package com.example.mathgame.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.mathgame.data.GamePreferences
import com.example.mathgame.data.MathQuestionGenerator
import com.example.mathgame.model.Difficulty
import com.example.mathgame.model.FeedbackStatus
import com.example.mathgame.model.GameMode
import com.example.mathgame.model.GameState
import com.example.mathgame.model.InputMethod
import com.example.mathgame.model.MathOperation
import com.example.mathgame.util.SoundManager
import com.example.mathgame.util.VibrationHelper
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MathGameViewModel(application: Application) : AndroidViewModel(application) {

    private val preferences = GamePreferences(application)
    private val soundManager = SoundManager()
    private val vibrationHelper = VibrationHelper(application)

    private var timerJob: Job? = null
    private var feedbackResetJob: Job? = null

    private val _gameState = MutableStateFlow(
        GameState(
            currentQuestion = MathQuestionGenerator.generateQuestion(
                MathOperation.ADDITION,
                Difficulty.EASY
            ),
            soundEnabled = preferences.isSoundEnabled(),
            vibrationEnabled = preferences.isVibrationEnabled(),
            bestStreak = preferences.getBestStreak()
        )
    )
    val gameState: StateFlow<GameState> = _gameState.asStateFlow()

    fun startGame(
        operation: MathOperation,
        difficulty: Difficulty,
        inputMethod: InputMethod,
        gameMode: GameMode
    ) {
        timerJob?.cancel()
        feedbackResetJob?.cancel()

        val initialQuestion = MathQuestionGenerator.generateQuestion(operation, difficulty)
        _gameState.update {
            it.copy(
                currentQuestion = initialQuestion,
                score = 0,
                streak = 0,
                bestStreak = preferences.getBestStreak(),
                totalAnswered = 0,
                totalCorrect = 0,
                operation = operation,
                difficulty = difficulty,
                inputMethod = inputMethod,
                gameMode = gameMode,
                timeRemainingSeconds = if (gameMode == GameMode.TIME_ATTACK) 60 else 0,
                isGameOver = false,
                userEnteredText = "",
                feedbackStatus = FeedbackStatus.IDLE,
                selectedOptionIndex = null,
                showCelebration = false
            )
        }

        if (gameMode == GameMode.TIME_ATTACK) {
            startTimer()
        }
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val currentRemaining = _gameState.value.timeRemainingSeconds
                if (currentRemaining <= 1) {
                    onTimeExpired()
                    break
                } else {
                    _gameState.update { it.copy(timeRemainingSeconds = currentRemaining - 1) }
                }
            }
        }
    }

    private fun onTimeExpired() {
        val state = _gameState.value
        preferences.saveHighScore(state.operation, state.gameMode, state.score)
        preferences.saveBestStreak(state.bestStreak)
        _gameState.update {
            it.copy(
                timeRemainingSeconds = 0,
                isGameOver = true
            )
        }
    }

    fun submitMultipleChoiceAnswer(optionIndex: Int) {
        val state = _gameState.value
        if (state.isGameOver) return
        val chosenValue = state.currentQuestion.options.getOrNull(optionIndex) ?: return

        _gameState.update { it.copy(selectedOptionIndex = optionIndex) }

        if (chosenValue == state.currentQuestion.correctAnswer) {
            handleCorrectAnswer()
        } else {
            handleWrongAnswer()
        }
    }

    fun onNumpadDigit(digit: String) {
        if (_gameState.value.isGameOver) return
        if (_gameState.value.userEnteredText.length >= 6) return // prevent excessive length
        _gameState.update {
            it.copy(
                userEnteredText = it.userEnteredText + digit,
                feedbackStatus = FeedbackStatus.IDLE
            )
        }
    }

    fun onNumpadBackspace() {
        if (_gameState.value.isGameOver) return
        _gameState.update {
            if (it.userEnteredText.isNotEmpty()) {
                it.copy(
                    userEnteredText = it.userEnteredText.dropLast(1),
                    feedbackStatus = FeedbackStatus.IDLE
                )
            } else it
        }
    }

    fun onNumpadClear() {
        _gameState.update {
            it.copy(
                userEnteredText = "",
                feedbackStatus = FeedbackStatus.IDLE
            )
        }
    }

    fun onNumpadSubmit() {
        val state = _gameState.value
        if (state.isGameOver) return
        val enteredInt = state.userEnteredText.toIntOrNull() ?: return

        if (enteredInt == state.currentQuestion.correctAnswer) {
            handleCorrectAnswer()
        } else {
            handleWrongAnswer()
        }
    }

    private fun handleCorrectAnswer() {
        val state = _gameState.value
        val newStreak = state.streak + 1
        val newBestStreak = maxOf(newStreak, state.bestStreak)
        val streakBonus = (newStreak / 3) * 5
        val pointsEarned = 10 + streakBonus
        val newScore = state.score + pointsEarned

        preferences.incrementLifetimeSolved()
        preferences.saveBestStreak(newBestStreak)
        preferences.saveHighScore(state.operation, state.gameMode, newScore)

        val isMilestone = newStreak > 0 && (newStreak % 5 == 0)

        if (isMilestone) {
            soundManager.playMilestoneSound(state.soundEnabled)
        } else {
            soundManager.playCorrectSound(state.soundEnabled)
        }
        vibrationHelper.vibrateSuccess(state.vibrationEnabled)

        val nextQuestion = MathQuestionGenerator.generateQuestion(state.operation, state.difficulty)

        val bonusTime = if (state.gameMode == GameMode.TIME_ATTACK) 2 else 0

        _gameState.update {
            it.copy(
                currentQuestion = nextQuestion,
                score = newScore,
                streak = newStreak,
                bestStreak = newBestStreak,
                totalAnswered = it.totalAnswered + 1,
                totalCorrect = it.totalCorrect + 1,
                timeRemainingSeconds = if (it.gameMode == GameMode.TIME_ATTACK) it.timeRemainingSeconds + bonusTime else it.timeRemainingSeconds,
                userEnteredText = "",
                selectedOptionIndex = null,
                feedbackStatus = FeedbackStatus.CORRECT,
                showCelebration = isMilestone
            )
        }

        scheduleFeedbackReset()
    }

    private fun handleWrongAnswer() {
        val state = _gameState.value
        soundManager.playWrongSound(state.soundEnabled)
        vibrationHelper.vibrateError(state.vibrationEnabled)

        val timePenalty = if (state.gameMode == GameMode.TIME_ATTACK) 2 else 0
        val remaining = maxOf(0, state.timeRemainingSeconds - timePenalty)

        _gameState.update {
            it.copy(
                streak = 0,
                totalAnswered = it.totalAnswered + 1,
                timeRemainingSeconds = remaining,
                userEnteredText = "",
                selectedOptionIndex = null,
                feedbackStatus = FeedbackStatus.WRONG
            )
        }

        if (state.gameMode == GameMode.TIME_ATTACK && remaining <= 0) {
            onTimeExpired()
        }

        scheduleFeedbackReset()
    }

    private fun scheduleFeedbackReset() {
        feedbackResetJob?.cancel()
        feedbackResetJob = viewModelScope.launch {
            delay(600L)
            _gameState.update {
                if (it.feedbackStatus != FeedbackStatus.IDLE) {
                    it.copy(feedbackStatus = FeedbackStatus.IDLE)
                } else it
            }
        }
    }

    fun dismissCelebration() {
        _gameState.update { it.copy(showCelebration = false) }
    }

    fun toggleSound() {
        val updated = !_gameState.value.soundEnabled
        preferences.setSoundEnabled(updated)
        _gameState.update { it.copy(soundEnabled = updated) }
    }

    fun toggleVibration() {
        val updated = !_gameState.value.vibrationEnabled
        preferences.setVibrationEnabled(updated)
        _gameState.update { it.copy(vibrationEnabled = updated) }
    }

    fun getHighScore(operation: MathOperation, mode: GameMode): Int {
        return preferences.getHighScore(operation, mode)
    }

    fun getLifetimeSolved(): Int {
        return preferences.getLifetimeSolved()
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
        feedbackResetJob?.cancel()
        soundManager.release()
    }
}
