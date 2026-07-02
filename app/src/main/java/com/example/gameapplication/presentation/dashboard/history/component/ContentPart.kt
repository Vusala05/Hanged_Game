package com.example.gameapplication.presentation.dashboard.history.component

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.gameapplication.common.components.CustomSegmentControl
import com.example.gameapplication.domain.uimodel.GamesUiModel
import com.example.gameapplication.domain.uimodel.LeaderBoardUiModel
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.dashboard.history.HistoryContract
import com.example.gameapplication.presentation.dashboard.history.util.Tab
import com.example.gameapplication.presentation.dashboard.home.HomeContract



@Composable
fun ContentPart(
    modifier: Modifier = Modifier,
    gameList: List<GamesUiModel>,
    postIntent : (HistoryContract.Intent) -> Unit,
    currentUserId : String,
    leaderboardList: List<LeaderBoardUiModel>,
    selectedTab: Tab,
    onTabSelected: (Tab) -> Unit,
) {

    Column(
        modifier = modifier
            .fillMaxSize()
    ) {


        CustomSegmentControl(
            modifier = Modifier.padding(horizontal = BaseTheme.dimens.dp28),
            items = Tab.entries.toList() ,
            selectedItem = selectedTab,
            onItemSelected = { tab -> onTabSelected(tab) }
        )

        Spacer(modifier = Modifier.height(BaseTheme.dimens.dp07))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = BaseTheme.dimens.dp12),
            verticalArrangement = Arrangement.spacedBy(BaseTheme.dimens.dp04)
        ) {
            when (selectedTab) {
                Tab.HISTORY -> {
                    items(gameList) { game ->
                        HistoryGameCard(
                           isWon = currentUserId == game.winner.id,
                            roomName = "Room Name",
                            scoreChange = if(currentUserId == game.winner.id) 256 else 0,
                            game = game,
                            onClickGame = {
                                postIntent(HistoryContract.Intent.ClickGame(visible = true, gameId = game.id))
                            }
                        )
                    }
                }
                Tab.LEADERBOARD -> {
                    items(leaderboardList) { user ->
                        LeaderboardUserItem(
                            isCurrentUser = currentUserId == user.userId,
                            leaderBoardUiModel = user
                        )
                    }
                }
            }
        }
    }
}