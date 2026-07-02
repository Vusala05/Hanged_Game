package com.example.gameapplication.presentation.dashboard.game

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gameapplication.data.model.gameDetailModels.Game
import com.example.gameapplication.domain.uimodel.SocketPlayerUiModel
import com.example.gameapplication.domain.usecases.GuessLetterUseCase
import com.example.gameapplication.domain.usecases.GuessWordUseCase
import com.example.gameapplication.domain.usecases.LeaveRoomUseCase
import com.example.gameapplication.domain.usecases.ObserveGameOverUseCase
import com.example.gameapplication.domain.usecases.ObserveGameSettingsUpdateUseCase
import com.example.gameapplication.domain.usecases.ObserveGameStartedUseCase
import com.example.gameapplication.domain.usecases.ObserveGameUpdatedUseCase
import com.example.gameapplication.domain.usecases.ObservePlayerEliminatedUseCase
import com.example.gameapplication.domain.usecases.ObservePlayerJoinedUseCase
import com.example.gameapplication.domain.usecases.ObservePlayerLeftUseCase
import com.example.gameapplication.domain.usecases.ObservePlayerReadyUpdateUseCase
import com.example.gameapplication.domain.usecases.ObserveRoomStateUseCase
import com.example.gameapplication.domain.usecases.ObserveTurnUseCase
import com.example.gameapplication.domain.usecases.ReadyUseCase
import com.example.gameapplication.domain.usecases.UnReadyUseCase
import com.example.gameapplication.presentation.dashboard.game.util.GameOverType
import com.example.gameapplication.presentation.dashboard.game.util.KeyboardKeyStatus
import com.example.gameapplication.presentation.dashboard.game.util.LetterNotification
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
    val observeGameUpdatedUseCase:  ObserveGameUpdatedUseCase,
    val observeGameSettingsUpdateUseCase: ObserveGameSettingsUpdateUseCase,
    val observePlayerEliminatedUseCase: ObservePlayerEliminatedUseCase,
    val observeGameOverUseCase: ObserveGameOverUseCase,
    val observeRoomStateUseCase: ObserveRoomStateUseCase,
    val guessLetterUseCase: GuessLetterUseCase,
    val guessWordUseCase: GuessWordUseCase,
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
        observeRoomState()
        observePlayerLeftEvent()
        observeGameStarted()
        observeTurn()
        observeGameUpdated()
        observeGameSettingsUpdate()
        observePlayerEliminated()
        observeGameOver()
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
            is GameContract.Intent.GuessWord -> {
                _state.update { it.copy(guessedWord = intent.guessedWord) }
            }
            is GameContract.Intent.SendGuessedWord -> {
                 sendGuessWord()
            }
            is GameContract.Intent.RemoveGuessedLetter -> {
                _state.update { currentState ->
                    currentState.copy(guessedLetterNotificationList = currentState.guessedLetterNotificationList.drop(1))
                }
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
                    val updatedPlayers = currentState.players.map { existingPlayer ->
                        val player = response.players.find { it.id == existingPlayer.userId }
                        if(player!=null){
                            existingPlayer.copy(
                                socketId = player.socketId,
                                isReady = player.ready ?:false,
                                eliminated = player.eliminated,
                                score = player.score

                            )
                        } else{
                            existingPlayer
                        }
                    }

                    currentState.copy(isGameStarted = true ,
                        wordLength = response.wordLength ?: currentState.wordLength,
                          players = updatedPlayers)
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
                    isMyTurn = response.userId == currentState.userId,
                    hasGuessedThisTurn = false,
                    userCanGuessWord = false,
                    guessedWord = ""
                )
            }

            }
        }
    }

    private fun keyClickEvent(key : String){
        if(!_state.value.isMyTurn) return
        if(_state.value.hasGuessedThisTurn) return
        Log.e("KEYY",key)
       viewModelScope.launch {
           guessLetterUseCase(
               userId = _state.value.userId,
               roomId = _state.value.roomId,
               letter = key
           )
       }
        _state.update { it.copy(hasGuessedThisTurn = true) }
    }
    private fun observeGameUpdated(){
        Log.e("GAME_UPDATE","FUNC ISLEYIR")
        Log.e("GAME_UPDATE", _state.value.userId)
        Log.e("GAME_UPDATE","FUNC ISLEYIR")
        viewModelScope.launch {
            observeGameUpdatedUseCase().collect { response ->
                Log.e("GAME_UPDATE", "${response.correct} ${response.discovered}")
                _state.update { currentState ->
                    val letterNotification = LetterNotification(
                        guessedBy = response.guessedBy,
                        guessedLetter = response.guessedLetter,
                        correct =  response.correct
                    )
                    val updatedKeyList = currentState.keyList.map { row ->
                        row.map { key ->
                            if (key.char.equals(response.guessedLetter, ignoreCase = true)) {
                                key.copy(
                                    keyboardKeyStatus = if (response.correct)
                                        KeyboardKeyStatus.CORRECT
                                    else
                                        KeyboardKeyStatus.WRONG
                                )
                            } else key
                        }
                    }

                    currentState.copy(
                        keyList = updatedKeyList,
                        discoveredWord = response.discovered ?: currentState.discoveredWord,
                        wrongGuessCount = response.wrongGuesses ?: currentState.wrongGuessCount,
                        guessedLetterNotificationList = (currentState.guessedLetterNotificationList + letterNotification).takeLast(2)
                    )
                }
            }
        }
    }
    private fun observeRoomState() {
        viewModelScope.launch {
            observeRoomStateUseCase().collect { response ->
                _state.update { currentState ->
                    val updatedPlayers = response.players?.map { player ->
                        SocketPlayerUiModel(
                            userId = player.id ?: "",
                            userName = player.name ?: "",
                            isReady = player.ready ?: false,
                            eliminated = player.eliminated ?: false,
                            score = player.score ?: 0
                        )
                    } ?: currentState.players

                    currentState.copy(
                        players = updatedPlayers,
                        isGameStarted = response.started ?: currentState.isGameStarted,
                        discoveredWord = response.discovered?.takeIf { it.isNotEmpty() } ?: currentState.discoveredWord,
                        wrongGuessCount = response.wrongGuesses ?: currentState.wrongGuessCount,
                        wordLength = response.discovered?.size ?: currentState.wordLength
                    )
                }
            }
        }
    }
    private fun observeGameSettingsUpdate(){
        viewModelScope.launch {
            observeGameSettingsUpdateUseCase().collect { response ->
                _state.update { currentState ->
                    Log.e("GUESS_WORD","WORK")
                    currentState.copy(userCanGuessWord = response.canGuessWord ?: currentState.userCanGuessWord) }
            }
        }
    }

    private fun observePlayerEliminated(){
        viewModelScope.launch {
            observePlayerEliminatedUseCase().collect { response ->
                _state.update { currentState ->
                    val updatedPlayers = currentState.players.map { existingPlayer ->
                        if(existingPlayer.userId == response.userId){
                            existingPlayer.copy(eliminated = true)
                        } else{
                            existingPlayer
                        }
                    }
                    val gameOverType = if(response.userId == currentState.userId) GameOverType.CURRENT_USER_ELIMINATED
                    else currentState.gameOverType
                    currentState.copy(players =updatedPlayers, gameOverType = gameOverType, isGameFinalStateBottomSheetExist = response.userId == currentState.userId)
                }
            }
        }
    }

    private fun sendGuessWord(){
        if(_state.value.guessedWord.isEmpty()) return
        viewModelScope.launch {
            guessWordUseCase(
                userId = _state.value.userId,
                roomId = _state.value.roomId,
                guess = _state.value.guessedWord
            )
        }
        _state.update { it.copy(
            userCanGuessWord = false,
            guessedWord = "") }
    }
    private fun observeGameOver(){
        viewModelScope.launch {
            observeGameOverUseCase().collect { response ->
             _state.update { currentState ->
                 val gameOverType = when{
                     response.winner==null -> GameOverType.IT_IS_DRAW
                     response.winner == currentState.userId -> GameOverType.CURRENT_USER_WON
                     else -> GameOverType.USER_WON

                 }
                 currentState.copy(hasWinner = response.hasWinner ?: false,
                     word = response.word ?:"",
                     winner = response.winner ?: "",
                     gameOverType = gameOverType,
                     isGameFinalStateBottomSheetExist = true) }
            }
        }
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











