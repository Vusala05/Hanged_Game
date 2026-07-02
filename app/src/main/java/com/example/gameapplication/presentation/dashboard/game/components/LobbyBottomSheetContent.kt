package com.example.gameapplication.presentation.dashboard.game.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import com.example.gameapplication.domain.uimodel.SocketPlayerUiModel
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.dashboard.game.GameContract
import com.example.gameapplication.presentation.ui.theme.LocalColors


@Composable
fun LobbyBottomSheetContent(
    modifier: Modifier = Modifier,
    state : GameContract.State,
    playersList: List<SocketPlayerUiModel>,
    maxPlayers: Int,
) {
    val colors = LocalColors.current
   // val playersList = if(state.isGameStarted) state.playingPlayers else state.players

    Column(
        modifier = modifier
            .width(width = BaseTheme.dimens.roomStatusWidth)
            .clip(RoundedCornerShape(  BaseTheme.dimens.dp08))
            .background(Color(0xFF2E3740)),
            //.padding(horizontal = 24.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(width = BaseTheme.dimens.dp06, height = BaseTheme.dimens.dp02)
                .clip(RoundedCornerShape(BaseTheme.dimens.cardRadius))
                .background(Color(0xFF5A6270))
        )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp05))

        Text(
            text = "Players",
            color = colors.onBackgroundText,
            style = BaseTheme.textStyle.t14
        )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp02))

        Text(
            text = "${playersList.size}/$maxPlayers",
            color = colors.onBackgroundText,
            style = BaseTheme.textStyle.t10
            )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp06))

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp03),
            contentPadding = PaddingValues(bottom = BaseTheme.dimens.dp08)
        ) {
            items(maxPlayers) { index ->
                if (index < playersList.size) {
                    val player = playersList[index]
                    PlayerLobbyItem(
                        userName = player.userName,
                        currentState = player.isReady,
                        eliminated = state.isEliminated
                    )
                } else {
                    if (!state.isGameStarted) {
                        PlayerLobbyItem(
                            userName = null,
                            currentState = false,
                            eliminated = state.isEliminated
                        )
                    }
                }
            }
        }
    }
}
