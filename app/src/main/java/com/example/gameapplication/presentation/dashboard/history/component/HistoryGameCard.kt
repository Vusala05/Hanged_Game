package com.example.gameapplication.presentation.dashboard.history.component

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gameapplication.data.model.gameDetailModels.Game
import com.example.gameapplication.domain.uimodel.GamesUiModel
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Drawables
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun HistoryGameCard(
    modifier: Modifier = Modifier,
    isWon : Boolean,
    roomName : String,
    scoreChange : Int,
    game: GamesUiModel,
    onClickGame : (String) -> Unit
) {
    val colors = LocalColors.current
    val sideIndicatorColor = if (isWon) Color(0xFF3EB481) else Color(0xFFC40100)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(BaseTheme.dimens.historyGameCardHeight),
        shape = RoundedCornerShape(BaseTheme.dimens.cardRadius),
        colors = CardDefaults.cardColors (
            containerColor = Color(0xFF2A303C)
        ),
        onClick = {onClickGame(game.id)}
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(BaseTheme.dimens.dp05)
                    .background(sideIndicatorColor)
            )

            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = BaseTheme.dimens.dp05, vertical = BaseTheme.dimens.dp05),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.fillMaxHeight(),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = game.word.replaceFirstChar{ it.uppercase() },
                            style = BaseTheme.textStyle.t24,
                            color = colors.onSecondaryColor
                        )
                        Text(
                            text = roomName,
                            style = BaseTheme.textStyle.t10,
                            color = colors.onBackgroundText
                        )
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp09),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(
                            BaseTheme.dimens.dp02)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(
                                    BaseTheme.dimens.dp02
                                )
                            ) {
                                Icon(
                                    painter = painterResource(Drawables.user_group_icon),
                                    contentDescription = null,
                                    tint = Color.Unspecified,
                                    modifier = Modifier.size(BaseTheme.dimens.iconSize)
                                )
                                Text(
                                    text = game.players.size.toString(),
                                    style = BaseTheme.textStyle.t12,
                                    color = colors.onBackgroundText
                                )
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(
                                    BaseTheme.dimens.dp02
                                )
                            ) {
                                Icon(
                                    painter = painterResource(Drawables.level_icon),
                                    contentDescription = null,
                                    tint = Color.Unspecified,
                                    modifier = Modifier.size(BaseTheme.dimens.iconSize)
                                )
                                Text(
                                    text = game.difficulty,
                                    style = BaseTheme.textStyle.t12,
                                    color = colors.onBackgroundText
                                )
                            }
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(
                            BaseTheme.dimens.dp02)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(
                                    BaseTheme.dimens.dp02
                                )
                            ) {
                                Icon(
                                    painter = painterResource(Drawables.language_icon),
                                    contentDescription = null,
                                    tint = Color.Unspecified,
                                    modifier = Modifier.size(BaseTheme.dimens.iconSize)
                                )
                                Text(
                                    text = game.language,
                                    style = BaseTheme.textStyle.t12,
                                    color = colors.onBackgroundText
                                )
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(
                                    BaseTheme.dimens.dp02
                                )
                            ) {
                                Icon(
                                    painter = painterResource(Drawables.calendar),
                                    contentDescription = null,
                                    tint = Color.Unspecified,
                                    modifier = Modifier.size(BaseTheme.dimens.iconSize)
                                )
                                Text(
                                    text = game.createdAt,
                                    style = BaseTheme.textStyle.t12,
                                    color = colors.onBackgroundText
                                )
                            }
                        }
                    }
                }

                Column(
                    modifier = Modifier.fillMaxHeight(),
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp06)
                    ) {
                        Text(
                            text = scoreChange.toString(),
                            style = BaseTheme.textStyle.t12Bold,
                            color = colors.onBackgroundText
                        )
                        Icon(
                            painter = painterResource(Drawables.next_icon),
                            contentDescription = null,
                            tint = Color.Transparent,
                            modifier = Modifier.size(width = BaseTheme.dimens.dp04, height = BaseTheme.dimens.dp08)
                        )
                    }

                    val visibleCount = 2
                    val extraCount = game.players.size - visibleCount
                    Log.e("SIZE","${game.players.size}")
                    Row(
                        horizontalArrangement = Arrangement.spacedBy((-6).dp)
                    ) {
                        game.players.take(visibleCount).forEach { player ->
                            Box(
                                modifier = Modifier
                                    .size(BaseTheme.dimens.dp10)
                                    .background(colors.onBackgroundText, shape = CircleShape)
                                    .border(BaseTheme.dimens.dpHalf, Color(0xFF2A303C), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = player.name.first().toString().uppercase(),
                                    style = BaseTheme.textStyle.t10,
                                    color = Color.Black
                                )
                            }
                        }

                        if (extraCount > 0) {
                            Box(
                                modifier = Modifier
                                    .size(BaseTheme.dimens.dp10)
                                    .background(colors.onBackgroundText, shape = CircleShape)
                                    .border(BaseTheme.dimens.dpHalf, Color(0xFF2A303C), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "+$extraCount",
                                    style = BaseTheme.textStyle.t10,
                                    color = Color.Black
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}