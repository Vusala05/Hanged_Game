package com.example.gameapplication.presentation.dashboard.history

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.example.gameapplication.presentation.core.BaseTheme
import com.example.gameapplication.presentation.core.Drawables
import com.example.gameapplication.presentation.dashboard.history.component.ContentPart
import com.example.gameapplication.presentation.dashboard.history.component.GameDetailBottomSheetContent
import com.example.gameapplication.presentation.dashboard.history.component.ScoreStatisticsCard
import kotlinx.coroutines.flow.SharedFlow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryContent(
    state: HistoryContract.State,
    effect: SharedFlow<HistoryContract.Effect>,
    postIntent : (HistoryContract.Intent) -> Unit,
    onBackClick : () -> Unit
){
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "")
                },
                navigationIcon = {
                    IconButton(onClick = {
                        onBackClick()
                    }) {
                        Icon(
                            painter = painterResource(id = Drawables.back),
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            ScoreStatisticsCard(
                user = state.userScore,
                modifier = Modifier.padding(BaseTheme.dimens.dp05)
            )

            ContentPart(
                modifier = Modifier.padding(horizontal = BaseTheme.dimens.dp07),
                gameList = state.gamesList,
                currentUserId = state.currentUserId,
                leaderboardList = state.leaderBoardList,
                selectedTab = state.selectedTab,
                onTabSelected = { tab ->
                    postIntent(HistoryContract.Intent.OnClickTab(tab = tab))
                },
                postIntent = postIntent
            )
            if(state.isDetailBottomSheetVisible)
            ModalBottomSheet(
                onDismissRequest = {
                 postIntent(HistoryContract.Intent.ClickGame(visible = false, gameId = ""))
                },
                sheetState = sheetState,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                containerColor = Color(0xFF2A303C),
                shape = RoundedCornerShape(BaseTheme.dimens.dp08)
            ) {
                GameDetailBottomSheetContent(
                    gameDetail = state.gamesDetail,
                    currentUserId = state.currentUserId
                )
            }

        }
    }

}