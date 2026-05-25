package com.example.gameapplication.presentation.dashboard.room

import com.example.gameapplication.presentation.dashboard.room.util.DifficultyLevel


object RoomContract {

    sealed interface Intent {
        data class SetRoomName (val roomName : String) : Intent
       // data class SelectLanguage (val languageCode : String) : Intent
        data class SelectLevel (val difficultyLevel: DifficultyLevel) : Intent
        data object PreviousClick : Intent
        data object NextClick : Intent
        data class SelectMaxPlayer(val count : Int) : Intent
        data class ClickCreateRoom(val currentUserId: String, val username: String) : Intent
    }

    sealed interface Effect {
        data class ShowError(val message: String) : Effect

    }

    data class State (
        val roomName : String = "",
       // val selectedLanguageCode :() -> String ={ Language.getLanguageFromIndex(0).languageCode},
        val selectedLanguageIndex : Int = 0,
        val maxPlayers : Int = 0,
        val selectedDifficulty : DifficultyLevel = DifficultyLevel.EASY,
        val isLoading : Boolean = false,
        val roomCreatedSuccessfully : Boolean = false


    )
}