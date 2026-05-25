package com.example.gameapplication.presentation.dashboard.room

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gameapplication.data.core.constants.AppErrors
import com.example.gameapplication.presentation.dashboard.room.util.Language
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


@HiltViewModel
class RoomViewModel @Inject constructor() : ViewModel(){
    private val _state = MutableStateFlow(RoomContract.State())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<RoomContract.Effect>()
    val effect = _effect.asSharedFlow()
    val totalLanguagesSize = Language.entries.size
    fun onIntent(intent : RoomContract.Intent){
        when(intent){
            is RoomContract.Intent.NextClick -> {
                val nextIndex = (_state.value.selectedLanguageIndex + 1) % totalLanguagesSize
                _state.update { it.copy(selectedLanguageIndex = nextIndex)}
            }

            is RoomContract.Intent.PreviousClick -> {
                val prevIndex = if (_state.value.selectedLanguageIndex - 1 < 0) {
                    totalLanguagesSize - 1
                } else {
                     _state.value.selectedLanguageIndex - 1
                }
                _state.update { it.copy(selectedLanguageIndex = prevIndex ) }
            }

            is RoomContract.Intent.SetRoomName ->{
                if (intent.roomName.length > 30) {
                        viewModelScope.launch {
                         _effect.emit(RoomContract.Effect.ShowError(AppErrors.isRoomNameTooLong))
                    }
                        return
                }

              _state.update {it.copy(roomName = intent.roomName)}
            }

            is RoomContract.Intent.SelectLevel ->{
                _state.update { it.copy(selectedDifficulty = intent.difficultyLevel) }
            }

            is RoomContract.Intent.SelectMaxPlayer ->{
              _state.update { it.copy(maxPlayers = intent.count) }
            }

            is RoomContract.Intent.ClickCreateRoom ->{


            }

        }
    }
}