package com.example.mathgame.model

enum class Difficulty(
    val title: String,
    val description: String,
    val stars: Int
) {
    EASY("Easy", "Great for beginners and quick warm-ups", 1),
    MEDIUM("Medium", "Balanced test of arithmetic speed", 2),
    HARD("Hard", "Advanced numbers for sharp math wizards", 3)
}
