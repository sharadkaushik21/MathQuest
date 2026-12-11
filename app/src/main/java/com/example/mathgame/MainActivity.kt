package com.example.mathgame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.mathgame.model.Difficulty
import com.example.mathgame.model.GameMode
import com.example.mathgame.model.InputMethod
import com.example.mathgame.model.MathOperation
import com.example.mathgame.ui.screens.GameScreen
import com.example.mathgame.ui.screens.HomeScreen
import com.example.mathgame.ui.screens.StatsDialog
import com.example.mathgame.ui.theme.MathGameTheme
import com.example.mathgame.ui.viewmodel.MathGameViewModel
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.RequestConfiguration

enum class Screen {
    HOME,
    GAME
}

class MainActivity : ComponentActivity() {

    private val viewModel: MathGameViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        // Configure AdMob for child safety and compliance, then initialize
        val configuration = RequestConfiguration.Builder()
            .setTestDeviceIds(listOf("440E65FF9022190106ED5A9AD166739F")) // User's physical device
            .setTagForChildDirectedTreatment(RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE)
            .setMaxAdContentRating(RequestConfiguration.MAX_AD_CONTENT_RATING_G)
            .build()
            
        MobileAds.setRequestConfiguration(configuration)
        MobileAds.initialize(this) {}

        setContent {
            MathGameTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MathGameApp(viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
fun MathGameApp(viewModel: MathGameViewModel) {
    val gameState by viewModel.gameState.collectAsState()
    var currentScreen by remember { mutableStateOf(Screen.HOME) }
    var showStatsDialog by remember { mutableStateOf(false) }

    when (currentScreen) {
        Screen.HOME -> {
            HomeScreen(
                lifetimeSolved = viewModel.getLifetimeSolved(),
                bestStreak = gameState.bestStreak,
                soundEnabled = gameState.soundEnabled,
                vibrationEnabled = gameState.vibrationEnabled,
                onToggleSound = { viewModel.toggleSound() },
                onToggleVibration = { viewModel.toggleVibration() },
                onStartGame = { operation, difficulty, inputMethod, gameMode ->
                    viewModel.startGame(operation, difficulty, inputMethod, gameMode)
                    currentScreen = Screen.GAME
                },
                onShowStats = { showStatsDialog = true }
            )
        }

        Screen.GAME -> {
            GameScreen(
                gameState = gameState,
                onBackToHome = { currentScreen = Screen.HOME },
                onToggleSound = { viewModel.toggleSound() },
                onToggleVibration = { viewModel.toggleVibration() },
                onSelectMultipleChoiceOption = { viewModel.submitMultipleChoiceAnswer(it) },
                onNumpadDigit = { viewModel.onNumpadDigit(it) },
                onNumpadBackspace = { viewModel.onNumpadBackspace() },
                onNumpadClear = { viewModel.onNumpadClear() },
                onNumpadSubmit = { viewModel.onNumpadSubmit() },
                onDismissCelebration = { viewModel.dismissCelebration() },
                onRestartGame = {
                    viewModel.startGame(
                        operation = gameState.operation,
                        difficulty = gameState.difficulty,
                        inputMethod = gameState.inputMethod,
                        gameMode = gameState.gameMode
                    )
                }
            )
        }
    }

    if (showStatsDialog) {
        StatsDialog(
            lifetimeSolved = viewModel.getLifetimeSolved(),
            bestStreak = gameState.bestStreak,
            getHighScore = { op, mode -> viewModel.getHighScore(op, mode) },
            onDismiss = { showStatsDialog = false }
        )
    }
}
