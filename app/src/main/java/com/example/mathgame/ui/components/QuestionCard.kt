package com.example.mathgame.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mathgame.model.FeedbackStatus
import com.example.mathgame.model.InputMethod
import com.example.mathgame.model.MathQuestion
import com.example.mathgame.ui.theme.CorrectGreen
import com.example.mathgame.ui.theme.WrongRed

@Composable
fun QuestionCard(
    question: MathQuestion,
    feedbackStatus: FeedbackStatus,
    inputMethod: InputMethod,
    userEnteredText: String,
    modifier: Modifier = Modifier
) {
    // Dynamic border color based on answer feedback
    val borderColor by animateColorAsState(
        targetValue = when (feedbackStatus) {
            FeedbackStatus.CORRECT -> CorrectGreen
            FeedbackStatus.WRONG -> WrongRed
            FeedbackStatus.IDLE -> MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
        },
        animationSpec = tween(durationMillis = 200, easing = FastOutSlowInEasing),
        label = "questionBorderColor"
    )

    // Pulse scale effect on correct answer
    val scale by animateFloatAsState(
        targetValue = if (feedbackStatus == FeedbackStatus.CORRECT) 1.05f else 1.0f,
        animationSpec = tween(durationMillis = 200),
        label = "questionScale"
    )

    // Shake offset effect on wrong answer
    val shakeOffset by animateFloatAsState(
        targetValue = if (feedbackStatus == FeedbackStatus.WRONG) 12f else 0f,
        animationSpec = tween(durationMillis = 80),
        label = "shakeOffset"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .scale(scale)
            .offset { IntOffset(shakeOffset.toInt(), 0) }
            .border(width = 3.dp, color = borderColor, shape = RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 28.dp, horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Operation tag badge
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        Brush.horizontalGradient(
                            listOf(
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                                MaterialTheme.colorScheme.secondary.copy(alpha = 0.15f)
                            )
                        )
                    )
                    .padding(horizontal = 14.dp, vertical = 6.dp)
            ) {
                Text(
                    text = question.operation.title.uppercase(),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.2.sp
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Main equation display
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "${question.operand1}  ${question.operation.symbol}  ${question.operand2}  =",
                    fontSize = 38.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.padding(horizontal = 6.dp))

                // Answer placeholder or current typed input
                val answerDisplay = if (inputMethod == InputMethod.NUMPAD) {
                    if (userEnteredText.isEmpty()) "?" else userEnteredText
                } else {
                    "?"
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            when (feedbackStatus) {
                                FeedbackStatus.CORRECT -> CorrectGreen.copy(alpha = 0.2f)
                                FeedbackStatus.WRONG -> WrongRed.copy(alpha = 0.2f)
                                FeedbackStatus.IDLE -> MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                            }
                        )
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = answerDisplay,
                        fontSize = 38.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = when (feedbackStatus) {
                            FeedbackStatus.CORRECT -> CorrectGreen
                            FeedbackStatus.WRONG -> WrongRed
                            FeedbackStatus.IDLE -> MaterialTheme.colorScheme.primary
                        }
                    )
                }
            }

            // Subtitle indicator on feedback
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = when (feedbackStatus) {
                    FeedbackStatus.CORRECT -> "Awesome! Next question coming up..."
                    FeedbackStatus.WRONG -> "Try again! You can do it!"
                    FeedbackStatus.IDLE -> "Calculate and select the right answer"
                },
                style = MaterialTheme.typography.bodyMedium,
                color = when (feedbackStatus) {
                    FeedbackStatus.CORRECT -> CorrectGreen
                    FeedbackStatus.WRONG -> WrongRed
                    FeedbackStatus.IDLE -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                },
                fontWeight = FontWeight.Medium
            )
        }
    }
}
