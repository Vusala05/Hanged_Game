package com.example.gameapplication.presentation.dashboard.history.component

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import com.example.gameapplication.domain.uimodel.UserUiModel
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Drawables
import com.example.gameapplication.presentation.dashboard.history.HistoryContract
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun ScoreStatisticsCard(
    user : UserUiModel,
    modifier: Modifier = Modifier
) {
    val colors = LocalColors.current
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(BaseTheme.dimens.historyCardHeight),
        shape = RoundedCornerShape(BaseTheme.dimens.cardRadius),
        colors = CardDefaults.cardColors(
            containerColor = colors.secondaryColor
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
             Icon(
                 painter = painterResource(id = Drawables.ic_trophy),
                 contentDescription = null,
                 modifier = Modifier.align(Alignment.CenterEnd).alpha(0.15f).size(BaseTheme.dimens.trophySize),
                 tint = Color.Transparent
             )

            Column(
                modifier = Modifier.fillMaxSize()
                    .padding(vertical = BaseTheme.dimens.dp10, horizontal = BaseTheme.dimens.dp10),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Total Score",
                        style = BaseTheme.textStyle.t11,
                        color = colors.onSecondaryColor
                    )
                    Text(
                        text = user.totalScore.toString(),
                        style = BaseTheme.textStyle.t24.copy(fontWeight = FontWeight.W700),
                        color = colors.onSecondaryColor
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp08)
                ) {
                    StatMiniBox(title = "Games", value = user.totalGames, modifier = Modifier.weight(1f))
                    StatMiniBox(title = "Wins", value = user.wins, modifier = Modifier.weight(1f))
                    StatMiniBox(title = "Loses", value = user.losses, modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun StatMiniBox(
    title: String,
    value: Int,
    modifier: Modifier = Modifier
) {
    val colors = LocalColors.current
    Box(
        modifier = modifier
            .height(BaseTheme.dimens.dp22)
            .background(
                color = colors.onSecondaryColor.copy(alpha = 0.12f),
                shape = RoundedCornerShape(BaseTheme.dimens.dp04)
            )
            .padding(horizontal = BaseTheme.dimens.dp04, vertical = BaseTheme.dimens.dp04)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = title,
                style = BaseTheme.textStyle.t10Medium,
                color = colors.onSecondaryColor.copy(alpha = 0.5f)
            )
            Text(
                text = value.toString(),
                style = BaseTheme.textStyle.t16,
                color = colors.onSecondaryColor
            )
        }
    }
}