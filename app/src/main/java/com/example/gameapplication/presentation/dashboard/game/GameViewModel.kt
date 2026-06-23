package com.example.gameapplication.presentation.dashboard.game

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gameapplication.domain.uimodel.SocketPlayerUiModel
import com.example.gameapplication.domain.usecases.GuessLetterUseCase
import com.example.gameapplication.domain.usecases.LeaveRoomUseCase
import com.example.gameapplication.domain.usecases.ObserveGameStartedUseCase
import com.example.gameapplication.domain.usecases.ObserveGameUpdatedUseCase
import com.example.gameapplication.domain.usecases.ObservePlayerJoinedUseCase
import com.example.gameapplication.domain.usecases.ObservePlayerLeftUseCase
import com.example.gameapplication.domain.usecases.ObservePlayerReadyUpdateUseCase
import com.example.gameapplication.domain.usecases.ObserveTurnUseCase
import com.example.gameapplication.domain.usecases.ReadyUseCase
import com.example.gameapplication.domain.usecases.UnReadyUseCase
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
    val observePlayerJoinedUseCase: ObservePlayerJoinedUseCase,
    val observePlayerReadyUpdateUseCase: ObservePlayerReadyUpdateUseCase,
    val observePlayerLeftUseCase: ObservePlayerLeftUseCase,
    val observeGameStartedUseCase: ObserveGameStartedUseCase,
    val observeTurnUseCase: ObserveTurnUseCase,
    val observeGameUpdated: ObserveGameUpdatedUseCase,
    val guessLetterUseCase: GuessLetterUseCase,
    val readyUseCase: ReadyUseCase,
    val unReadyUseCase: UnReadyUseCase,
    val leaveRoomUseCase: LeaveRoomUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(GameContract.State())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<GameContract.Effect>()
    val effect = _effect.asSharedFlow()

    init {
        observePlayerJoinedEvent()
        observePlayerReadyUpdateEvent()
        observePlayerLeftEvent()
        observeGameStarted()
        observeTurn()
        observeGameUpdated()
    }

    fun onIntent (intent : GameContract.Intent){
        when(intent){
            is GameContract.Intent.KeyClick -> {
                Log.e("KEYY","KEY KLIK OLUNUR")
                keyClickEvent(intent.keyBoardKey.char)
            }
            is GameContract.Intent.LoadInitialState -> {
                loadInitialState(intent.roomId,intent.userId,intent.language,intent.difficulty,intent.currentPlayersCount,intent.maxPlayersCount)
            }
            is GameContract.Intent.OnExitClick -> {
                leaveRoomEvent()
            }
            is GameContract.Intent.OnReadyUpdateClick -> {
               updateReadyEvent(intent.readyStatus)
            }
            is GameContract.Intent.OnGroupClick -> {
                _state.update { it.copy(isLobbyBottomSheetVisible = intent.visibility) }
            }
            is GameContract.Intent.OnBackClickBottomSheet ->{
                _state.update { it.copy(isExitBottomSheetVisible = intent.visibility) }
            }

        }
    }
    private fun loadInitialState( roomId : String, userId : String, language : String,difficulty : String, currentPlayersCount : Int, maxPlayersCount : Int ){
       _state.update { it.copy(roomId = roomId, userId = userId, language = language, difficulty = difficulty, currentPlayersCount = currentPlayersCount, maxPlayersCount = maxPlayersCount ) }
    }

    private fun updateReadyEvent(readyStatus : Boolean){
        if (_state.value.userId.isEmpty())
            return
        viewModelScope.launch {
            val currentState = _state.value
            if (!readyStatus) {
                readyUseCase(
                    roomId = currentState.roomId,
                    userId = currentState.userId,
                    difficulty = currentState.difficulty,
                    language = currentState.language
                )
            } else{
                unReadyUseCase(
                    roomId = currentState.roomId,
                    userId = currentState.userId

                )
            }

        }

    }
    private fun observePlayerReadyUpdateEvent() {
        viewModelScope.launch {
            observePlayerReadyUpdateUseCase().collect { updatedUser ->
                _state.update { currentState ->
                     currentState.copy(
                         isUserReady =
                             if(updatedUser.userId == currentState.userId) {
                                 updatedUser.ready ?: currentState.isUserReady
                             } else{
                                 currentState.isUserReady
                             },
                         players = currentState.players.map { player ->
                        if (player.userId == updatedUser.userId){
                            player.copy(isReady = updatedUser.ready ?: player.isReady)
                        } else{
                            player
                        }
                    } )

                }

            }
        }
    }
    private fun observePlayerJoinedEvent() {
        viewModelScope.launch {
            observePlayerJoinedUseCase().collect { joinedUser ->
                _state.update { currentState ->
                    val isAlreadyPlayerExist = currentState.players.any { it.userId == joinedUser.userId }
                    if(!isAlreadyPlayerExist){
                        val newPlayer = SocketPlayerUiModel(
                            userId = joinedUser.userId,
                            userName = joinedUser.userName,
                            isReady = false
                        )
                        currentState.copy(players = currentState.players + newPlayer)
                    } else{
                        currentState
                    }
                }

            }
        }
    }

    private fun leaveRoomEvent(){
        if(_state.value.userId.isEmpty())
            return
        viewModelScope.launch {
            leaveRoomUseCase(
                roomId = _state.value.roomId,
                userId = _state.value.userId
            )
            _state.update { GameContract.State() }
            _effect.emit(GameContract.Effect.NavigateBack)
        }

    }
    private fun observeGameStarted(){
        viewModelScope.launch {
            observeGameStartedUseCase().collect { response ->
                _state.update { currentState ->
                    currentState.copy(isGameStarted = true ,wordLength = response.wordLength ?: currentState.wordLength, playingPlayers = response.players)
                }

            }
        }
    }
    private fun observeTurn(){
        viewModelScope.launch {
            observeTurnUseCase().collect { response ->
            _state.update { currentState ->
                Log.e("UPDATE","${response.name}")
                currentState.copy(
                    currentTurnId = response.userId ?: currentState.currentTurnId,
                    currentTurnName = response.name ?: currentState.currentTurnName,
                    isMyTurn = response.userId == currentState.userId
                )
            }

            }
        }
    }

    private fun keyClickEvent(key : String){
        if(!_state.value.isMyTurn) return
        if(_state.value.guessedKeysList.contains(key)) return
        Log.e("KEYY",key)
       viewModelScope.launch {
           guessLetterUseCase(
               userId = _state.value.userId,
               roomId = _state.value.roomId,
               letter = key
           )
       }
        _state.update { it.copy(guessedKeysList = it.guessedKeysList + key) }
    }
    private fun observeGameUpdated(){

    }
    private fun observePlayerLeftEvent() {
        viewModelScope.launch {
            observePlayerLeftUseCase().collect { user ->

                _state.update { currentState ->
                   val userExist =  currentState.players.any { it.userId == user.userId }
                    if(!userExist) {
                        return@update currentState
                    }
                    val updatedUserList = currentState.players.filterNot { it.userId == user.userId }
                    currentState.copy(players = updatedUserList)
                }



                }

            }
        }
    }











