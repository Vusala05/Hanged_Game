package com.example.gameapplication.common.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.example.gameapplication.presentation.core.BaseTheme

@Composable
fun AppButton(
    modifier: Modifier = Modifier.fillMaxWidth(),
    action: () -> Unit,
    isLoading: Boolean = false,
    text: String,
    textColor : Color,
    borderColor: Color,
    enabled  : Boolean = false,
    buttonContainerColor: Color,
    buttonDisableContainerColor : Color?=null
) {

    Button(
        modifier = modifier,
        shape = RoundedCornerShape(BaseTheme.dimens.buttonRadius),
        border = BorderStroke(width = BaseTheme.dimens.dpHalf, color = borderColor),
        colors = ButtonDefaults.buttonColors(
            containerColor = buttonContainerColor,
            disabledContainerColor = buttonDisableContainerColor ?: buttonContainerColor ),
        onClick = action,
        enabled = enabled
    ) {
        AnimatedVisibility(
            visible = isLoading,
            enter = slideInHorizontally(
                initialOffsetX = { -it * 3 }
            ) + fadeIn(),
            exit = slideOutHorizontally(
                targetOffsetX = { it * 2 }
            ) + fadeOut()
        ) {
            CircularProgressIndicator()

        }

        if (!isLoading)

            Text(
                text = text,
                style = BaseTheme.textStyle.t16Bold.copy(fontWeight = FontWeight.W500),
                color = textColor
            )


    }

}


