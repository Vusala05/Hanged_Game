package com.example.gameapplication.data.socket

import android.util.Log
import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.data.core.constants.AppErrors
import com.example.gameapplication.data.model.SocketEventResponse
import com.example.gameapplication.data.model.roomModels.RoomUpdateResponse
import javax.inject.Inject
import io.socket.client.Socket
import io.socket.emitter.Emitter
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.launch
import org.json.JSONObject
import javax.inject.Singleton

@Singleton
class SocketService @Inject constructor(val socket:Socket) {
    //PlayerJoined
    private val _playerJoinedFlow = MutableSharedFlow<SocketEventResponse.GamePlayerJoined>(replay = 1)
    val playerJoinedFlow = _playerJoinedFlow.asSharedFlow()

    //PlayerLeft
    private val _playerLeftFlow = MutableSharedFlow<SocketEventResponse.PlayerLeftResponse>(replay = 5)
    val playerLeftFlow = _playerLeftFlow.asSharedFlow()

    //GameStart
    private val _gameStartFlow = MutableSharedFlow<SocketEventResponse.GameStartedResponse>(replay = 5)
    val gameStartFlow = _gameStartFlow.asSharedFlow()

    //Turn
    private val _turnFlow = MutableSharedFlow<SocketEventResponse.TurnResponse>(replay = 5)
    val turnFlow = _turnFlow.asSharedFlow()

    //GameUpdate
    private val _gameUpdateFlow = MutableSharedFlow<SocketEventResponse.GameUpdateResponse>(replay = 5)
    val gameUpdateFlow = _gameUpdateFlow.asSharedFlow()

    //GameSettingsUpdate
    private val _gameSettingsUpdateFlow = MutableSharedFlow<SocketEventResponse.GameSettingsUpdateResponse>(replay = 5)
    val gameSettingsUpdateFlow = _gameSettingsUpdateFlow.asSharedFlow()

    //PlayerEliminated
    private val _playerEliminatedFlow = MutableSharedFlow<SocketEventResponse.PlayerEliminatedResponse>(replay = 5)
    val playerEliminatedFlow = _playerEliminatedFlow.asSharedFlow()

    //GameOver
    private val _gameOverFlow = MutableSharedFlow<SocketEventResponse.GameOverResponse>(replay = 5)
    val gameOverFlow = _gameOverFlow.asSharedFlow()

    //RoomState
    private val _roomStateFlow = MutableSharedFlow<SocketEventResponse.RoomStateResponse>(replay = 1)
    val roomStateFlow = _roomStateFlow.asSharedFlow()

    private var isConnected = false

    fun connect() {
        if (!isConnected) {
            Log.d("SOCKET", "Trying to connect...")
            startListeners()

            socket.on(Socket.EVENT_CONNECT) {
                Log.d("SOCKET", "Connected")
            }

            socket.on(Socket.EVENT_CONNECT_ERROR) { args ->
                Log.e("SOCKET", "Connection error: ${args.firstOrNull()}")
            }
            socket.connect()
            isConnected = true
        }
    }

    fun disconnect() {
        socket.disconnect()
        isConnected = false
    }

    private fun startListeners() {

        socket.on("playerJoined") { args ->
            val json = args[0] as JSONObject

            CoroutineScope(Dispatchers.IO).launch {
                _playerJoinedFlow.emit(
                    SocketEventResponse.GamePlayerJoined(
                        userId = json.getString("userId"),
                        username = json.getString("username")
                    )
                )

            }
        }
        socket.on("playerLeft") { args ->
            val json = args[0] as JSONObject

            CoroutineScope(Dispatchers.IO).launch {
                _playerLeftFlow.emit(
                    SocketEventResponse.PlayerLeftResponse(
                        userId = json.getString("userId")
                    )
                )

            }
        }

        socket.on("gameStarted") { args ->
            val json = args[0] as JSONObject
            val playersArray = json.getJSONArray("players")
            val players = mutableListOf<SocketEventResponse.Players>()
            Log.e("GAME_STARTED","${json.getInt("wordLength")}")
            for(i in 0 until playersArray.length()){
                val player = playersArray.getJSONObject(i)
                players.add(
                    SocketEventResponse.Players(
                        id = player.getString("id"),
                        socketId = player.getString("socketId"),
                        name = player.getString("name"),
                        ready = player.getBoolean("ready"),
                        eliminated = player.getBoolean("eliminated"),
                        score = player.getInt("score")                    )
                )
            }
            CoroutineScope(Dispatchers.IO).launch {
                _gameStartFlow.emit(
                    SocketEventResponse.GameStartedResponse(
                        wordLength = json.getInt("wordLength"),
                        players = players
                    )
                )
            }
        }
        socket.on("roomState") { args ->
            val json = args[0] as JSONObject
            val playersArray = json.getJSONArray("players")
            val players = mutableListOf<SocketEventResponse.Players>()

            for (i in 0 until playersArray.length()) {
                val player = playersArray.getJSONObject(i)
                players.add(
                    SocketEventResponse.Players(
                        id = player.optString("id").takeIf { it.isNotEmpty() },
                        socketId = player.optString("socketId").takeIf { it.isNotEmpty() },
                        name = player.optString("name").takeIf { it.isNotEmpty() },
                        ready = if (player.has("ready")) player.getBoolean("ready") else null,
                        eliminated = if (player.has("eliminated")) player.getBoolean("eliminated") else null,
                        score = if (player.has("score")) player.getInt("score") else null
                    )
                )
            }

            val discoveredLetters = mutableListOf<String>()
            if (json.has("discovered")) {
                val discoveredArray = json.getJSONArray("discovered")
                for (i in 0 until discoveredArray.length()) {
                    discoveredLetters.add(discoveredArray.getString(i))
                }
            }

            CoroutineScope(Dispatchers.IO).launch {
                _roomStateFlow.emit(
                    SocketEventResponse.RoomStateResponse(
                        roomId = json.optString("roomId").takeIf { it.isNotEmpty() },
                        players = players,
                        started = if (json.has("started")) json.getBoolean("started") else null,
                        discovered = discoveredLetters.ifEmpty { null },
                        wrongGuesses = if (json.has("wrongGuesses")) json.getInt("wrongGuesses") else null,
                        currentTurn = if (json.has("currentTurn")) json.getBoolean("currentTurn") else null
                    )
                )
            }
        }
        socket.on("turn") { args ->
            val json = args[0] as JSONObject

            CoroutineScope(Dispatchers.IO).launch {
                _turnFlow.emit(
                    SocketEventResponse.TurnResponse(
                        userId = json.getString("userId"),
                        name = json.getString("name")
                    )
                )

            }
        }

        socket.on("gameUpdate") { args ->
            val json = args[0] as JSONObject
            Log.e("DISCOVERED",json.toString())
            val discoveredLetters = mutableListOf<String>()
            if(json.has("discovered")) {
                val discoveredArray = json.getJSONArray("discovered")
                for (i in 0 until discoveredArray.length()) {
                    val letter = discoveredArray.getString(i)
                    discoveredLetters.add( letter)
                }
            }
            Log.e("GAME_UPDATE", " Emitden evvel :${json.getString("correct")} ${discoveredLetters}")

            CoroutineScope(Dispatchers.IO).launch {

                _gameUpdateFlow.emit(
                    SocketEventResponse.GameUpdateResponse(
                        guessedBy = json.getString("guessedBy"),
                        guessedLetter = json.getString("guessedLetter"),
                        correct = json.getBoolean("correct"),
                        wrongGuesses = if(json.has("wrongGuesses"))json.getInt("wrongGuesses") else null,
                        playerScore = if(json.has("playerScore"))json.getInt("playerScore") else null,
                        discovered = discoveredLetters.ifEmpty { null }
                    )
                )
                Log.e("GAME_UPDATE", " Emitden sonra :${json.getString("correct")} ${discoveredLetters}")

            }
        }

        socket.on("gameSettingsUpdate") { args ->
            val json = args[0] as JSONObject

            CoroutineScope(Dispatchers.IO).launch {
                _gameSettingsUpdateFlow.emit(
                    SocketEventResponse.GameSettingsUpdateResponse(
                        canGuessWord = json.getBoolean("canGuessWord")
                    )
                )

            }
        }



        socket.on("playerEliminated") { args ->
            val json = args[0] as JSONObject

            CoroutineScope(Dispatchers.IO).launch {
                _playerEliminatedFlow.emit(
                    SocketEventResponse.PlayerEliminatedResponse(
                        userId = json.getString("userId")
                    )
                )

            }
        }

        socket.on("gameOver") { args ->
            val json = args[0] as JSONObject

            CoroutineScope(Dispatchers.IO).launch {
                _gameOverFlow.emit(
                    SocketEventResponse.GameOverResponse(
                        winner = json.getString("winner"),
                        word = json.getString("word"),
                        hasWinner = json.getBoolean("hasWinner")
                    )
                )

            }
        }


    }

    fun Socket.emitJson(event: String, vararg pairs: Pair<String, Any>) {
        try {
            val json = JSONObject().apply {
                pairs.forEach { (key, value) ->
                    put(key, value)
                }
            }
            this.emit(event, json)
            ContentState.Success(Unit)

        } catch (e: Exception) {
            ContentState.Error(e.localizedMessage ?: AppErrors.unknownError)
        }

    }

    fun joinRoomEvent(
        roomId: String,
        userId: String,
        username: String,
        difficulty: String,
        language: String
    ) {
        socket.emitJson(
            event = "joinRoom",
            "roomId" to roomId,
            "userId" to userId,
            "username" to username,
            "difficulty" to difficulty,
            "language" to language
        )
    }

    fun readyEvent(
        roomId: String,
        userId: String,
        difficulty: String,
        language: String
    ) {
        socket.emitJson(
            "ready",
            "roomId" to roomId,
            "userId" to userId,
            "difficulty" to difficulty,
            "language" to language
        )
    }

    fun unReadyEvent(
        roomId: String,
        userId: String
    ) {
        socket.emitJson(
            "unready",
            "roomId" to roomId,
            "userId" to userId
        )
    }

    fun leaveRoomEvent(
        roomId: String,
        userId: String
    ) {
        socket.emitJson(
            "leaveRoom",
            "roomId" to roomId,
            "userId" to userId
        )
        Log.e("PLAYER_LEFT", "Leave room isleyir!!!")
    }

    fun guessLetterEvent(
        roomId: String,
        userId: String,
        letter: String
    ) {
        socket.emitJson(
            "guessLetter",
            "roomId" to roomId,
            "userId" to userId,
            "letter" to letter
        )
    }

    fun guessWordEvent(
        roomId: String,
        userId: String,
        guess: String
    ) {
        socket.emitJson(
            "guessWord",
            "roomId" to roomId,
            "userId" to userId,
            "guess" to guess
        )
    }
    fun <T> observeSocketUpdates(
        event: String,
        data: (JSONObject) -> T,
    ): Flow<T> = callbackFlow {
        val listener = Emitter.Listener { args ->
            val json = args[0] as JSONObject
            trySend(data(json))
        }
        socket.on(event, listener)
        awaitClose {
            socket.off(event, listener)
        }

    }

    fun observeRoomUpdates() = observeSocketUpdates(event = "roomUpdate", data = { json ->
        SocketEventResponse.RoomUpdateResponse(
            roomId = json.getString("roomId"),
            userId = json.getString("userId"),
            action = json.optString("type")
        )
    })


    fun observePlayerReadyUpdate() = observeSocketUpdates(event = "playerReadyUpdated", data = { json ->
        SocketEventResponse.PlayerReadyUpdatedResponse(
            userId = json.getString("userId"),
            ready = json.getBoolean("ready")
        )
    })


}