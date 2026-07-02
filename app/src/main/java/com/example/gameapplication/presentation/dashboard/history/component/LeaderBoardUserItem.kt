package com.example.gameapplication.presentation.dashboard.history.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.gameapplication.domain.uimodel.LeaderBoardUiModel
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Strings
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun LeaderboardUserItem(
    modifier: Modifier = Modifier,
    isCurrentUser : Boolean,
    leaderBoardUiModel: LeaderBoardUiModel,
) {
    val containerColor = if (isCurrentUser) Color(0xFF1B222E) else Color(0xFF232A37)
    val colors = LocalColors.current
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(if (isCurrentUser) BaseTheme.dimens.currentUserLeaderboardItemHeight else BaseTheme.dimens.LeaderboardItemHeight),
        shape = RoundedCornerShape(BaseTheme.dimens.cardRadius),
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        horizontal = BaseTheme.dimens.dp08,
                        vertical = BaseTheme.dimens.dp06
                    ),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (isCurrentUser) {
                    Text(
                        text = stringResource(Strings.your_ranking),
                        style = BaseTheme.textStyle.t16
                    )
                    Spacer(modifier = Modifier.height(BaseTheme.dimens.dp08))
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp04)
                    ) {
                        Text(
                            text = leaderBoardUiModel.rank.toString(),
                            style = BaseTheme.textStyle.t16Bold,
                            color = colors.onSecondaryColor,
                            textAlign = TextAlign.Center
                        )

                        Box(
                            modifier = Modifier
                                .size(BaseTheme.dimens.dp18)
                                .background(Color.Gray.copy(alpha = 0.3f), shape = CircleShape)
                                .border(1.dp, Color.White.copy(alpha = 0.7f), CircleShape)
                                .align(alignment = Alignment.CenterVertically)
                        )
                        Column {
                            Text(
                                text = leaderBoardUiModel.username,
                                style = BaseTheme.textStyle.t12,
                                color = colors.onSecondaryColor
                            )
                            if (isCurrentUser) {
                                Text(
                                    text = leaderBoardUiModel.userId,
                                    style = BaseTheme.textStyle.t10,
                                    color = colors.onBackgroundText
                                )
                            }
                        }
                    }

                    Text(
                        text = leaderBoardUiModel.totalScore.toString(),
                        style = BaseTheme.textStyle.t16Bold,
                        color = colors.onSecondaryColor
                    )
                }
            }
        }
    }
