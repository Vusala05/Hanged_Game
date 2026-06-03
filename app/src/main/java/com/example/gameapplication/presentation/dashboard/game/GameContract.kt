package com.example.gameapplication.presentation.dashboard.game

import com.example.gameapplication.domain.uimodel.GameDetailUiModel
import com.example.gameapplication.presentation.dashboard.game.util.KeyboardKey

object GameContract {

    sealed interface Intent {
        data class KeyClick(val key : String) : Intent
       // data class GetGameId ( val gameId : String) : Intent

    }

    sealed interface Effect {
        data class ShowError (val message : String) : Effect
    }

    data class State (
           val isLoading : Boolean = false,
           val keyList : List<List<KeyboardKey>> = emptyList(),
           val gameDetail : GameDetailUiModel = GameDetailUiModel.empty()
            )


}