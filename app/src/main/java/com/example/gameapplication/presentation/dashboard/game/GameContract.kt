package com.example.gameapplication.presentation.dashboard.game

import com.example.gameapplication.data.model.SocketEventResponse
import com.example.gameapplication.domain.uimodel.GameDetailUiModel
import com.example.gameapplication.domain.uimodel.PlayerUiModel
import com.example.gameapplication.domain.uimodel.SocketPlayerUiModel
import com.example.gameapplication.presentation.core.Strings
import com.example.gameapplication.presentation.dashboard.game.util.GameOverType
import com.example.gameapplication.presentation.dashboard.game.util.KeyboardKey
import com.example.gameapplication.presentation.dashboard.game.util.KeyboardProvider
import com.example.gameapplication.presentation.dashboard.game.util.LetterNotification

object GameContract {
    sealed interface Intent {
        data class KeyClick (val keyBoardKey : KeyboardKey) : Intent
        data class LoadInitialState ( val roomId : String, val userId : String,  val difficulty : String, val language : String, val currentPlayersCount : Int, val maxPlayersCount : Int) : Intent
        data class OnReadyUpdateClick (val readyStatus : Boolean) : Intent
        object OnExitClick : Intent
        data class OnBackClickBottomSheet (val visibility : Boolean ) : Intent
        data class OnGroupClick (val visibility : Boolean) : Intent
        data class GuessWord (val guessedWord : String ) : Intent
        data object SendGuessedWord : Intent
        data object RemoveGuessedLetter : Intent
    }

    sealed interface Effect {
        data class ShowError (val message : String) : Effect
        data object NavigateBack : Effect
    }

    data class State (
        val isLoading : Boolean = false,
        val isEliminated : Boolean = false,
        val socketId : String = "",
        val winner : String = "",
        val word : String = "",
        val hasWinner : Boolean = false,
        val keyList : List<List<KeyboardKey>> = KeyboardProvider.getInitialDefaultKeyBoard("az"),
        val guessedLetterNotificationList : List<LetterNotification> = emptyList(),
        val gameOverType : GameOverType? = null,
        val guessedKeysList : List<String> = emptyList(),
        val hasGuessedThisTurn : Boolean = false,
        val userCanGuessWord : Boolean = false,
        val difficulty : String = "",
        val language : String = "",
        val maxPlayersCount : Int = 0,
        val currentPlayersCount : Int = 0,
        val currentTurnName : String = "",
        val discoveredWord: List<String> = emptyList(),
        val guessedWord : String = "",
        val wrongGuessCount: Int = 0,
        val currentTurnId : String = "",
        val isMyTurn : Boolean = false,
        val userId : String = "",
        val userName : String = "",
        val roomId : String = "",
        val isUserReady: Boolean = false,
        val players: List<SocketPlayerUiModel> = emptyList(),
        val wordLength : Int = 0,
        val playingPlayers : List<SocketEventResponse.Players> = emptyList(),
        val statusMessage: Int = Strings.players_not_ready,
        val isGameStarted : Boolean = false,
        val isGuessWordTime : Boolean = false,
        val isLobbyBottomSheetVisible : Boolean = false,
        val isExitBottomSheetVisible : Boolean = false,
        val isGameFinalStateBottomSheetExist : Boolean = false
    )

}