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
    private val _playerJoinedFlow = MutableSharedFlow<SocketEventResponse.GamePlayerJoined>(replay = 10)
    val playerJoinedFlow = _playerJoinedFlow.asSharedFlow()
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
            Log.e("PLAYER_EVENT", "PLAYER JOINED listener daxilinde")
            val json = args[0] as JSONObject
            Log.e("PLAYER_EVENT", json.getString("userId"))
            Log.e("PLAYER_EVENT", json.getString("username"))

            CoroutineScope(Dispatchers.IO).launch {
                Log.e("PLAYER_EVENT", " emiteden evvel :${json.getString("username")}")
                Log.e(
                    "PLAYER_EVENT",
                    "Emit SocketService hash = ${this@SocketService.hashCode()}"
                )
                _playerJoinedFlow.emit(
                    SocketEventResponse.GamePlayerJoined(
                        userId = json.getString("userId"),
                        username = json.getString("username")
                    )
                )
                Log.e("PLAYER_EVENT", " emitden sonra :${json.getString("username")}")

            }
        }
        socket.on("gameStarted") { args ->
            val json = args[0] as JSONObject
            Log.d("PLAYER_EVENT", "gameStarted data: ${json.toString(4)}")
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
            "unReady",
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
    fun observePlayerLeft() = observeSocketUpdates(event = "playerLeft", data = { json ->
        SocketEventResponse.PlayerLeftResponse(
            userId = json.getString("userId"),
        )
    })
    fun observeGameStarted() = observeSocketUpdates(event = "gameStarted", data = { json ->
        SocketEventResponse.PlayerLeftResponse(
            userId = json.getString("userId"),
        )
    })
    fun observeTurn() = observeSocketUpdates(event = "turn", data = { json ->
        SocketEventResponse.TurnResponse(
            userId = json.getString("userId"),
            name = json.getString("name")
        )
    })

}