# 🧮 Math Quest - Android Math Gaming App

A modern, fast-paced mental math gaming Android application built with **Jetpack Compose**, **Material 3**, and **Kotlin**.

Players solve mathematical problems across four core operations—**Addition (+)**, **Subtraction (-)**, **Multiplication (×)**, and **Division (÷)**—plus a **Mixed Challenge (🎲)**. Every time the player answers correctly, a new problem is instantly generated, streaks build up, points are awarded, and festive visual and sound feedback triggers!

---

## ✨ Features

- **Four Core Math Operations + Mixed**:
  - ➕ **Addition (`+`)**: Single, double, and triple-digit sums.
  - ➖ **Subtraction (`-`)**: Clean, positive whole-number subtractions.
  - ✖️ **Multiplication (`×`)**: Times tables and rapid multi-digit products.
  - ➗ **Division (`÷`)**: Guaranteed clean, integer division with zero remainder (no decimals or division by zero!).
  - 🎲 **Mixed Mode**: Automatically randomizes operations on every single question for the ultimate mental test.
- **Instant Progression**:
  - When the player provides the correct answer:
    - 🎵 Immediate audio chime (via built-in Android `ToneGenerator`).
    - 📳 Tactile haptic vibration.
    - 🟢 Green pulse glow on the question card.
    - 🔥 Streak increases (+1) with bonus multiplier points.
    - 🎉 Confetti burst on streak milestones (5, 10, 15...).
    - ⚡ **Next question appears immediately**!
- **Two Flexible Input Styles**:
  - **Multiple Choice Mode**: 4 large, interactive cards (1 correct answer + 3 mathematically plausible distractors).
  - **Numeric Pad Mode**: Custom on-screen keypad (0-9, Clear, Backspace, Submit) for players who prefer typing exact digits.
- **Two Game Modes**:
  - **Practice / Zen Mode**: Relaxed, infinite questions with no timer pressure. Practice at your own pace.
  - **Time Rush Mode (60s)**: High-energy 60-second challenge. Every correct answer adds +2 bonus seconds; wrong answers carry a -2 second penalty.
- **Three Difficulty Levels**:
  - ⭐ **Easy**: Numbers 1–20; friendly for kids and quick warm-ups.
  - ⭐⭐ **Medium**: Numbers up to 100/150; tests everyday mental calculation.
  - ⭐⭐⭐ **Hard**: Advanced arithmetic for mental math wizards.
- **Audio & Haptic Controls**:
  - Built-in zero-latency synthesizer sounds (no external audio asset dependencies).
  - One-tap sound mute and vibration toggle on both home and gameplay screens.
- **Persistent High Scores & Statistics**:
  - Tracks lifetime questions solved, best streak, and Time Rush records per operation using Android `SharedPreferences`.

---

## 🏗️ Architecture & Tech Stack

- **UI Framework**: Modern declarative [Jetpack Compose](https://developer.android.com/jetpack/compose) with [Material 3](https://developer.android.com/develop/ui/compose/designsystems/material3).
- **Architecture**: MVVM (Model-View-ViewModel) + unidirectional state flow using Kotlin Coroutines & `StateFlow`.
- **Language**: Kotlin 2.0 with the Compose Compiler plugin.
- **Target SDK**: Android 14 (API 34) / Min SDK 24 (compatible with 99%+ of Android devices).

```
app/src/main/java/com/example/mathgame/
├── MainActivity.kt                # Single-activity Compose container & navigation
├── model/
│   ├── MathOperation.kt          # +, -, ×, ÷, 🎲 operations
│   ├── Difficulty.kt             # Easy, Medium, Hard
│   ├── MathQuestion.kt           # Question model & formatting
│   └── GameState.kt              # StateFlow state representation
├── data/
│   ├── MathQuestionGenerator.kt  # Algorithmic question & distractor generation
│   └── GamePreferences.kt        # High scores & lifetime stats persistence
├── util/
│   ├── SoundManager.kt           # Zero-latency synthesized tone feedback
│   └── VibrationHelper.kt        # Haptic tactile feedback
├── ui/
│   ├── viewmodel/
│   │   └── MathGameViewModel.kt  # Game engine, timer, and state management
│   ├── screens/
│   │   ├── HomeScreen.kt         # Operation, difficulty, and mode setup
│   │   ├── GameScreen.kt         # Primary gameplay screen
│   │   ├── GameOverDialog.kt     # Time Rush results dialog
│   │   └── StatsDialog.kt        # Lifetime statistics modal
│   ├── components/
│   │   ├── QuestionCard.kt       # Dynamic equation display with pulse/shake
│   │   ├── MultipleChoiceOptions.kt # 2x2 option button grid
│   │   ├── KeypadInput.kt        # On-screen numpad
│   │   ├── ScoreBoard.kt         # Score, streak, timer badges
│   │   ├── TopGameBar.kt         # Navigation and setting toggles
│   │   └── ConfettiEffect.kt     # Milestone celebration particle burst
│   └── theme/
│       ├── Color.kt              # Modern indigo, teal, emerald palette
│       ├── Type.kt               # Typography scales
│       └── Theme.kt              # Dynamic Material 3 light/dark support
```

---

## 🚀 How to Run the App

### Option A: Open with Android Studio (Recommended)
1. Open **Android Studio**.
2. Select **File > Open...** and choose this project directory: `/Users/sharad/Maths`.
3. Let Gradle sync dependencies automatically.
4. Select an Android Emulator or physical device (connected via USB / Wireless Debugging).
5. Click the green **Run (▶)** button or press `Shift + F10` / `Control + R`.

### Option B: Build via Command Line
Run the Gradle wrapper:
```bash
./gradlew assembleDebug
```
The compiled APK will be generated at:
`app/build/outputs/apk/debug/app-debug.apk`

To install directly to a connected device:
```bash
./gradlew installDebug
```

---

## 🧪 Running Unit Tests
A unit test suite verifying mathematical generation across 100+ random test cases per operator is included:
```bash
./gradlew testDebugUnitTest
```
