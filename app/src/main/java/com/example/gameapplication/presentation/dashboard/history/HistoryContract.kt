package com.example.gameapplication.presentation.dashboard.history

import com.example.gameapplication.domain.uimodel.GameDetailUiModel
import com.example.gameapplication.domain.uimodel.GamesUiModel
import com.example.gameapplication.domain.uimodel.LeaderBoardUiModel
import com.example.gameapplication.domain.uimodel.UserUiModel
import com.example.gameapplication.presentation.dashboard.history.util.Tab

object HistoryContract {

    sealed interface Intent {
        data class OnClickTab (val tab : Tab) : Intent
        //data class OnClickGame (val gameId : String) : Intent
        data class ClickGame(val visible : Boolean, val gameId : String?) : Intent
    }

    sealed interface Effect {
        data class ShowError(val message: String) : Effect

    }

    data class State(
        val isLoading : Boolean = false,
        val currentUserIsWon : Boolean = false,
        val isDetailBottomSheetVisible : Boolean = false,
        val leaderBoardList : List<LeaderBoardUiModel> = emptyList(),
        val gamesList : List<GamesUiModel> = emptyList(),
        val gamesDetail : GameDetailUiModel = GameDetailUiModel.empty(),
        val selectedTab : Tab = Tab.HISTORY,
        val userScore : UserUiModel = UserUiModel.empty,
        val currentUserId : String = "",
        val gameId : String = ""
    )
}