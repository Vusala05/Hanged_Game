package com.example.gameapplication.presentation.dashboard.game.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gameapplication.common.components.AppButton
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Strings
import com.example.gameapplication.presentation.dashboard.game.GameContract
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun ExitGameBottomSheetContent(
    modifier: Modifier = Modifier,
    postIntent : (GameContract.Intent) -> Unit,
    onStayClick: () -> Unit,
) {
    val colors = LocalColors.current
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = BaseTheme.dimens.dp10, vertical = BaseTheme.dimens.dp09),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {

        Text(
            text = stringResource(Strings.want_exist),
            color = colors.onBackgroundText ,
            style = BaseTheme.textStyle.t16.copy(fontWeight = FontWeight.W500 ),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = BaseTheme.dimens.dp14)
        )

        Text(
            text = stringResource(Strings.exist_info) ,
            color = colors.onBackgroundText,
            style = BaseTheme.textStyle.t15,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = BaseTheme.dimens.dp20)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = BaseTheme.dimens.dp07),
            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp06, alignment = Alignment.CenterHorizontally)
        ) {

            AppButton(
                modifier = Modifier.height(BaseTheme.dimens.exitBtnHeight).width(BaseTheme.dimens.exitBtnWidth),
                action = {
                    onStayClick()
                    Log.e("CLICK", "Stay kliklenir" )

                },
                enabled = true,
                text = stringResource(Strings.stay),
                textColor = colors.onSecondaryColor,
                borderColor = colors.onBackgroundText,
                buttonContainerColor = Color.Transparent,
                buttonDisableContainerColor = Color.Transparent
            )
            AppButton(
                modifier = Modifier.height(BaseTheme.dimens.exitBtnHeight).width(BaseTheme.dimens.exitBtnWidth),
                action = {
                    postIntent(GameContract.Intent.OnExitClick)
                    Log.e("CLICK", "Exit kliklenir" )
                },
                enabled = true,
                text = stringResource(Strings.exit_game),
                textColor = colors.onSecondaryColor,
                borderColor = Color.Unspecified,
                buttonContainerColor = colors.secondaryColor,
                buttonDisableContainerColor = colors.secondaryColor
            )

        }
    }
}

