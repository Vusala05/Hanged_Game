package com.example.gameapplication.presentation.dashboard.game.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.gameapplication.common.components.AppButton
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Drawables
import com.example.gameapplication.presentation.core.Strings
import com.example.gameapplication.presentation.dashboard.game.GameContract
import com.example.gameapplication.presentation.dashboard.game.util.GameOverType
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun FinalGameStatusContent(
    modifier: Modifier = Modifier,
    state: GameContract.State,
    onExitClick: () -> Unit,
    onViewResultsClick: () -> Unit,
) {
    val colors = LocalColors.current

    var isWordVisible by remember { mutableStateOf(false) }

    val blurRadius by animateFloatAsState(targetValue = if (isWordVisible) 0f else 12f, label = "BlurAnimation")
    val (title, text) = when(state.gameOverType ?: GameOverType.IT_IS_DRAW){
        GameOverType.CURRENT_USER_ELIMINATED -> {
            Strings.eliminated to Strings.eliminated_context
        }
        GameOverType.CURRENT_USER_WON -> {
            Strings.congratulation to Strings.congratulation_context
        }
        GameOverType.USER_WON-> {
            Strings.round_over to Strings.round_over_context
        }
        GameOverType.IT_IS_DRAW -> {
            Strings.it_is_draw to Strings.it_is_draw_context
        }
    }
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = BaseTheme.dimens.dp08, vertical = BaseTheme.dimens.dp07),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {

        Text(
            text = stringResource(title),
            style = BaseTheme.textStyle.t16.copy(fontWeight = FontWeight.W500),
            color = colors.onBackgroundText,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp10))

        Text(
            text = stringResource(text),
            style = BaseTheme.textStyle.t15,
            color = colors.onBackgroundText,
            textAlign = TextAlign.Center,
        )

        if (state.gameOverType == GameOverType.IT_IS_DRAW) {
            Spacer(modifier = Modifier.height(BaseTheme.dimens.dp20))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = state.word,
                    style = BaseTheme.textStyle.t16.copy(fontWeight = FontWeight.W600),
                    color = colors.onBackgroundText,
                    modifier = Modifier.blur(radius = blurRadius.dp)
                )

                Spacer(modifier = Modifier.width(BaseTheme.dimens.dp10))

                Icon(
                    painter = painterResource(if (isWordVisible) Drawables.visible_on else Drawables.visible_off),
                    contentDescription = "Toggle Word Visibility",
                    tint = colors.onBackgroundText.copy(alpha = 0.8f),
                    modifier = Modifier
                        .size(24.dp)
                        .clickable { isWordVisible = !isWordVisible }
                )
            }
        }

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp20))

        AppButton(
            modifier = Modifier.height(BaseTheme.dimens.dp22),
            text = stringResource(Strings.exit),
            textColor = colors.onSecondaryColor,
            borderColor = Color.Unspecified,
            enabled = true,
            buttonContainerColor = colors.secondaryColor,
            action = {
                onExitClick()
            }
        )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp04))

        AppButton(
            modifier = Modifier.height(BaseTheme.dimens.dp22),
            text = stringResource(Strings.view_result),
            textColor = colors.onSecondaryColor,
            borderColor = colors.onBackgroundText,
            enabled = true,
            buttonContainerColor = Color.Unspecified,
            action = {
                onViewResultsClick()
            }
        )
    }
}