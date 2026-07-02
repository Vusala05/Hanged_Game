package com.example.gameapplication.presentation.dashboard.history.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gameapplication.domain.uimodel.GameDetailUiModel
import com.example.gameapplication.domain.uimodel.PlayerUiModel
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Drawables
import com.example.gameapplication.presentation.ui.theme.LocalColors

@Composable
fun GameDetailBottomSheetContent(
    modifier: Modifier = Modifier,
    gameDetail: GameDetailUiModel,
    currentUserId: String,
) {
    val colors = LocalColors.current
    var isWordVisible by remember { mutableStateOf(false) }
    val isCurrentUserWinner = gameDetail.winner.id == currentUserId
    val statusText = if (isCurrentUserWinner) "Won" else "Lost"
    val statusColor = if (isCurrentUserWinner) Color(0xFF4CAF50) else Color(0xFFD61A0C)

    val activePlayers = gameDetail.players.filter { !it.eliminated }
    val eliminatedPlayers = gameDetail.players.filter { it.eliminated }


    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = BaseTheme.dimens.dp07, vertical = BaseTheme.dimens.dp14 )
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = gameDetail.roomName.replaceFirstChar { it.uppercase() },
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                            color = Color.White
                        )
                        Text(text = gameDetail.createdAt, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                    }

                    Box(
                        modifier = Modifier
                            .background(statusColor.copy(alpha = 0.2f), shape = RoundedCornerShape(
                                BaseTheme.dimens.buttonRadius))
                    ) {
                        Text(text = statusText, color = statusColor, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                    }
                }
            }

            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF232A37), shape = RoundedCornerShape(BaseTheme.dimens.dp08))
                        .padding(BaseTheme.dimens.dp08),
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp06)
                    ) {
                     Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            if (isCurrentUserWinner) {
                                Text(
                                    text = gameDetail.word.uppercase(),
                                    style = BaseTheme.textStyle.t24,
                                    letterSpacing = 2.sp,
                                    color = colors.onSecondaryColor
                                )
                            } else {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp03)
                                ) {
                                    Text(
                                        text = if (isWordVisible) gameDetail.word.uppercase() else "* ".repeat(gameDetail.word.length).trim(),
                                        style = BaseTheme.textStyle.t24,
                                        letterSpacing = 2.sp,
                                        color = colors.onSecondaryColor
                                    )
                                    IconButton(onClick = { isWordVisible = !isWordVisible }) {
                                        Icon(
                                            painter = painterResource(
                                                if (isWordVisible) Drawables.visible_off else Drawables.visible_on
                                            ),
                                            contentDescription = null,
                                            modifier = Modifier.size(width = BaseTheme.dimens.dp07, height = BaseTheme.dimens.dp05),
                                            tint = colors.onBackgroundText
                                        )
                                    }
                                }
                            }
                            Text(
                                text = "${gameDetail.language.replaceFirstChar { it.uppercase() }} | ${gameDetail.difficulty.replaceFirstChar { it.uppercase() }}",
                                style = BaseTheme.textStyle.t12,
                                color = colors.onBackgroundText
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp20, alignment = Alignment.CenterHorizontally)
                        ) {
                            val myScore = gameDetail.players.find { it.id == currentUserId }?.score ?: 0
                            DetailStatMiniBox(title = "Your score", value = myScore.toString(), modifier = Modifier.weight(1f))
                            DetailStatMiniBox(title = "Players", value = gameDetail.players.size.toString(), modifier = Modifier.weight(1f))
                            DetailStatMiniBox(title = "Wrong", value = "2/10", modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(BorderStroke(BaseTheme.dimens.dpHalf, Color(0xFFD4D413)), RoundedCornerShape(
                            BaseTheme.dimens.dp08))
                        .background(Color(0xFFD4D413).copy(alpha = 0.15f), RoundedCornerShape(BaseTheme.dimens.dp08))
                        .padding(horizontal = BaseTheme.dimens.dp05, vertical = BaseTheme.dimens.dp04),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        horizontalAlignment = Alignment.Start,
                    ) {
                        Text(
                            text = "Winner",
                            style = BaseTheme.textStyle.t10Medium,
                            color = colors.onBackgroundText
                        )
                        Text(
                            text = gameDetail.winner.name.replaceFirstChar { it.uppercase() },
                            style = BaseTheme.textStyle.t20.copy(fontWeight = FontWeight.W500),
                            color = colors.onSecondaryColor
                        )
                    }
                    Text(text = "${gameDetail.winner.score} points", style = BaseTheme.textStyle.t10Bold, color = Color(0xFFD4D413))

                }
            }

            if (activePlayers.isNotEmpty()) {
                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp02)
                    ) {
                        Icon(
                          painter = painterResource(Drawables.circle),
                            contentDescription = null,
                            modifier = Modifier.size(BaseTheme.dimens.dp03),
                            tint = Color(0xFF3EB481)
                        )
                        Text(
                            text = "Active Players (${activePlayers.size})",
                            style = BaseTheme.textStyle.t12,
                            color = colors.onBackgroundText
                        )
                    }
                }
                items(activePlayers) { player ->
                    PlayerRowItem(player = player, badgeColor = Color(0xFF3EB481), isWinner = gameDetail.winner.id == player.id)
                }
            }

            if (eliminatedPlayers.isNotEmpty()) {
                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp02)
                    ) {
                        Icon(
                            painter = painterResource(Drawables.circle),
                            contentDescription = null,
                            modifier = Modifier.size(BaseTheme.dimens.dp03),
                            tint = Color.Unspecified
                        )
                        Text(
                            text = "Active Players (${activePlayers.size})",
                            style = BaseTheme.textStyle.t12,
                            color = colors.onBackgroundText
                        )
                    }                }
                items(eliminatedPlayers) { player ->
                    PlayerRowItem(player = player, badgeColor = Color(0xFFD61A0C), isWinner = gameDetail.winner.id == player.id)
                }
            }
        }
    }
}

@Composable
fun DetailStatMiniBox(
    modifier: Modifier = Modifier,
    title: String,
    value: String,
) {
    val colors = LocalColors.current
    Column(
       // modifier = modifier.padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = title, style = BaseTheme.textStyle.t10Medium, color = colors.onBackgroundText, textAlign = TextAlign.Center)
        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp02))
        Text(text = value, style = BaseTheme.textStyle.t16 )
    }
}

@Composable
fun PlayerRowItem(
    player: PlayerUiModel,
    badgeColor: Color,
    isWinner : Boolean
) {
    val colors = LocalColors.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(badgeColor.copy(alpha = 0.15f), RoundedCornerShape(BaseTheme.dimens.dp08))
            .padding(horizontal = BaseTheme.dimens.dp05, vertical = BaseTheme.dimens.dp04),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(
                BaseTheme.dimens.dp05
            )
        ) {
            Box(
                modifier = Modifier
                    .size(BaseTheme.dimens.dp12)
                    .background(badgeColor.copy(alpha = 0.2f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = player.name.take(1).uppercase(),
                    color = colors.onSecondaryColor,
                    style = BaseTheme.textStyle.t15.copy(fontWeight = FontWeight.W500)
                )
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = player.name.replaceFirstChar { it.uppercase() },
                    style = BaseTheme.textStyle.t20Bold,
                    color = colors.onSecondaryColor
                )
                if (isWinner) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(Drawables.winner),
                            contentDescription = null,
                            modifier = Modifier.size(BaseTheme.dimens.dp04),
                            tint = Color(0xFFD4D413)
                        )
                        Text(
                            text = "Winner",
                            style = BaseTheme.textStyle.t12,
                            color = Color(0xFFD4D413)
                        )

                    }
                }
            }

        }
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = "${player.score}",
                style = BaseTheme.textStyle.t16Bold,
                color = colors.onSecondaryColor
            )
            Text(
                text = "points",
                style = BaseTheme.textStyle.t8,
                color = colors.onBackgroundText
            )
        }
    }
}
