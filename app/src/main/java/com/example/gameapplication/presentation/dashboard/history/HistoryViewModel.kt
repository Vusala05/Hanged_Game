package com.example.gameapplication.presentation.dashboard.history

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.domain.SessionManager
import com.example.gameapplication.domain.usecases.GetAllGamesUseCase
import com.example.gameapplication.domain.usecases.GetGameDetailUseCase
import com.example.gameapplication.domain.usecases.GetLeaderBoardUseCase
import com.example.gameapplication.domain.usecases.GetUserScoreUseCase
import com.example.gameapplication.presentation.dashboard.history.util.Tab
import com.example.gameapplication.presentation.dashboard.home.util.RoomStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HistoryViewModel @Inject constructor(
    val getAllGamesUseCase: GetAllGamesUseCase,
    val getLeaderBoardUseCase: GetLeaderBoardUseCase,
    val getGameDetailUseCase: GetGameDetailUseCase,
    val getUserScoreUseCase: GetUserScoreUseCase,
    val sessionManager: SessionManager
) : ViewModel() {

    private val _state = MutableStateFlow(HistoryContract.State())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<HistoryContract.Effect>()
    val effect = _effect.asSharedFlow()

    init {
        getAllGames()
        getUserScore()
        observeCurrentUser()
    }

    fun onIntent(intent: HistoryContract.Intent){
        when(intent){
            is HistoryContract.Intent.OnClickTab -> {
                _state.update { it.copy(selectedTab = intent.tab) }
              when(intent.tab){
                  Tab.HISTORY -> getAllGames()
                  Tab.LEADERBOARD -> getLeaderBoards()
              }
            }

            is HistoryContract.Intent.ClickGame ->{
                _state.update { it.copy(isDetailBottomSheetVisible = true, gameId = intent.gameId?: "") }
                getGameDetail(intent.gameId ?:"")
            }
        }
    }

    private fun getAllGames(){
        viewModelScope.launch {
                _state.update { it.copy(isLoading = true) }
                when(val res = getAllGamesUseCase()) {
                    is ContentState.Error -> {
                        _effect.emit(HistoryContract.Effect.ShowError(res.message))
                        Log.e("ERRORRR", res.message)
                        _state.update { it.copy(isLoading = false) }
                    }
                    is ContentState.Success -> {
                        val games = res.data
                        _state.update { it.copy(gamesList = games, isLoading = false) }
                    }

                }
            }
        }


    private fun getLeaderBoards(){
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            when(val res = getLeaderBoardUseCase()) {
                is ContentState.Error -> {
                    _effect.emit(HistoryContract.Effect.ShowError(res.message))
                    Log.e("ERRORRR", res.message)
                    _state.update { it.copy(isLoading = false) }
                }
                is ContentState.Success -> {
                    val leaderBoards = res.data
                    val sortedList = leaderBoards.sortedByDescending {
                        it.userId == _state.value.currentUserId
                    }
                    _state.update { it.copy(leaderBoardList = sortedList, isLoading = false) }
                }

            }
        }
    }


    private fun getGameDetail(gameId : String){
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            when(val res = getGameDetailUseCase(gameId = gameId)) {
                is ContentState.Error -> {
                    _effect.emit(HistoryContract.Effect.ShowError(res.message))
                    Log.e("ERRORRR", res.message)
                    _state.update { it.copy(isLoading = false) }
                }
                is ContentState.Success -> {
                    val gameDetail = res.data
                    _state.update { it.copy(gamesDetail = gameDetail, isLoading = false) }
                }

            }
        }

    }
    private fun getUserScore(){
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            when(val res = getUserScoreUseCase(userId = _state.value.currentUserId)) {
                is ContentState.Error -> {
                    _effect.emit(HistoryContract.Effect.ShowError(res.message))
                    Log.e("ERRORRR", res.message)
                    _state.update { it.copy(isLoading = false) }
                }
                is ContentState.Success -> {
                    val userScoreDetail = res.data
                    _state.update { it.copy(userScore = userScoreDetail, isLoading = false) }
                }

            }
        }

    }
    private fun observeCurrentUser(){
        viewModelScope.launch {
            sessionManager.observeUserInfo().collect { user ->
                if(user != null){
                    _state.update { it.copy( currentUserId = user.userId) }

                } else{
                    //handle naviqasiya
                }
            }
        }
    }
}