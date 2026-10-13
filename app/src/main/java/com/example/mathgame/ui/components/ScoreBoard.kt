package com.example.mathgame.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mathgame.model.GameMode
import com.example.mathgame.ui.theme.AccentFlame
import com.example.mathgame.ui.theme.WrongRed

@Composable
fun ScoreBoard(
    score: Int,
    streak: Int,
    bestStreak: Int,
    gameMode: GameMode,
    timeRemainingSeconds: Int,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Score item
            StatItem(
                label = "SCORE",
                value = score.toString(),
                valueColor = MaterialTheme.colorScheme.primary
            )

            // Streak item with Fire emoji
            StatItem(
                label = "STREAK",
                value = if (streak > 0) "🔥 $streak" else "0",
                valueColor = if (streak >= 3) AccentFlame else MaterialTheme.colorScheme.onSurface
            )

            // Best Streak
            StatItem(
                label = "BEST",
                value = "⭐ $bestStreak",
                valueColor = MaterialTheme.colorScheme.onSurface
            )

            // Timer (if Time Attack mode)
            if (gameMode == GameMode.TIME_ATTACK) {
                StatItem(
                    label = "TIME",
                    value = "${timeRemainingSeconds}s",
                    valueColor = if (timeRemainingSeconds <= 10) WrongRed else MaterialTheme.colorScheme.secondary
                )
            }
        }
    }
}

@Composable
private fun StatItem(
    label: String,
    value: String,
    valueColor: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.55f),
            letterSpacing = 0.8.sp
        )

        AnimatedContent(
            targetState = value,
            transitionSpec = {
                slideInVertically { height -> height } togetherWith
                        slideOutVertically { height -> -height }
            },
            label = "statAnim"
        ) { targetValue ->
            Text(
                text = targetValue,
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
                color = valueColor
            )
        }
    }
}
