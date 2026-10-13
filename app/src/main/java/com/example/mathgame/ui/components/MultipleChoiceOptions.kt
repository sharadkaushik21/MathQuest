package com.example.mathgame.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mathgame.model.FeedbackStatus
import com.example.mathgame.ui.theme.CorrectGreen
import com.example.mathgame.ui.theme.WrongRed

@Composable
fun MultipleChoiceOptions(
    options: List<Int>,
    correctAnswer: Int,
    selectedIndex: Int?,
    feedbackStatus: FeedbackStatus,
    onSelectOption: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Row 1: options 0 and 1
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            OptionButton(
                option = options.getOrElse(0) { 0 },
                index = 0,
                selectedIndex = selectedIndex,
                correctAnswer = correctAnswer,
                feedbackStatus = feedbackStatus,
                onClick = { onSelectOption(0) },
                modifier = Modifier.weight(1f)
            )

            OptionButton(
                option = options.getOrElse(1) { 0 },
                index = 1,
                selectedIndex = selectedIndex,
                correctAnswer = correctAnswer,
                feedbackStatus = feedbackStatus,
                onClick = { onSelectOption(1) },
                modifier = Modifier.weight(1f)
            )
        }

        // Row 2: options 2 and 3
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            OptionButton(
                option = options.getOrElse(2) { 0 },
                index = 2,
                selectedIndex = selectedIndex,
                correctAnswer = correctAnswer,
                feedbackStatus = feedbackStatus,
                onClick = { onSelectOption(2) },
                modifier = Modifier.weight(1f)
            )

            OptionButton(
                option = options.getOrElse(3) { 0 },
                index = 3,
                selectedIndex = selectedIndex,
                correctAnswer = correctAnswer,
                feedbackStatus = feedbackStatus,
                onClick = { onSelectOption(3) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun OptionButton(
    option: Int,
    index: Int,
    selectedIndex: Int?,
    correctAnswer: Int,
    feedbackStatus: FeedbackStatus,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isSelected = selectedIndex == index
    val isCorrect = option == correctAnswer

    val backgroundColor by animateColorAsState(
        targetValue = when {
            isSelected && feedbackStatus == FeedbackStatus.CORRECT -> CorrectGreen
            isSelected && feedbackStatus == FeedbackStatus.WRONG -> WrongRed
            // If the user picked wrong, also subtly reveal the correct answer in green
            feedbackStatus == FeedbackStatus.WRONG && isCorrect -> CorrectGreen.copy(alpha = 0.85f)
            else -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
        },
        label = "optionButtonBg"
    )

    val contentColor = when {
        isSelected || (feedbackStatus == FeedbackStatus.WRONG && isCorrect) -> Color.White
        else -> MaterialTheme.colorScheme.onPrimaryContainer
    }

    Button(
        onClick = onClick,
        modifier = modifier.height(72.dp),
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = contentColor
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 4.dp,
            pressedElevation = 1.dp
        )
    ) {
        Text(
            text = option.toString(),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
