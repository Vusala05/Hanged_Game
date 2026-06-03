package com.example.gameapplication.presentation.dashboard.game

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.domain.usecases.GetGameDetailUseCase
import com.example.gameapplication.presentation.dashboard.game.util.KeyboardProvider
import com.example.gameapplication.presentation.dashboard.home.HomeContract
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class GameViewModel @Inject constructor(
    val gameDetailUseCase: GetGameDetailUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(GameContract.State())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<GameContract.Effect>()
    val effect = _effect.asSharedFlow()

    init {
        //api dan gelecek!!!
        KeyboardProvider.getInitialDefaultKeyBoard("en")
    }

    fun onIntent (intent : GameContract.Intent){
        when(intent){
            is GameContract.Intent.KeyClick -> {

            }
            /*is GameContract.Intent.GetGameId -> {
                getGameDetail(intent.gameId)
            }*/
        }
    }
    private fun getGameDetail( gameId : String ){
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            when(val res = gameDetailUseCase(gameId)) {
                is ContentState.Error -> {
                    _effect.emit(GameContract.Effect.ShowError(res.message))
                    Log.e("ERRORRR_GAME_DETAIL", res.message)
                    _state.update { it.copy(isLoading = false) }
                }
                is ContentState.Success -> {
                    val gameDetailData = res.data
                    _state.update { it.copy( gameDetail = gameDetailData, isLoading = false) }
                }

            }
        }
    }


}