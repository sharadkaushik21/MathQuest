package com.example.mathgame.data

import android.content.Context
import android.content.SharedPreferences
import com.example.mathgame.model.GameMode
import com.example.mathgame.model.MathOperation

class GamePreferences(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("math_game_prefs", Context.MODE_PRIVATE)

    fun getHighScore(operation: MathOperation, mode: GameMode): Int {
        return prefs.getInt("high_score_${operation.name}_${mode.name}", 0)
    }

    fun saveHighScore(operation: MathOperation, mode: GameMode, score: Int) {
        val current = getHighScore(operation, mode)
        if (score > current) {
            prefs.edit().putInt("high_score_${operation.name}_${mode.name}", score).apply()
        }
    }

    fun getBestStreak(): Int {
        return prefs.getInt("best_streak_all_time", 0)
    }

    fun saveBestStreak(streak: Int) {
        val current = getBestStreak()
        if (streak > current) {
            prefs.edit().putInt("best_streak_all_time", streak).apply()
        }
    }

    fun incrementLifetimeSolved() {
        val current = prefs.getInt("lifetime_solved", 0)
        prefs.edit().putInt("lifetime_solved", current + 1).apply()
    }

    fun getLifetimeSolved(): Int {
        return prefs.getInt("lifetime_solved", 0)
    }

    fun isSoundEnabled(): Boolean {
        return prefs.getBoolean("sound_enabled", true)
    }

    fun setSoundEnabled(enabled: Boolean) {
        prefs.edit().putBoolean("sound_enabled", enabled).apply()
    }

    fun isVibrationEnabled(): Boolean {
        return prefs.getBoolean("vibration_enabled", true)
    }

    fun setVibrationEnabled(enabled: Boolean) {
        prefs.edit().putBoolean("vibration_enabled", enabled).apply()
    }
}
