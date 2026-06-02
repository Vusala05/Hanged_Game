package com.example.gameapplication.data.socket

import com.example.gameapplication.data.model.roomModels.RoomUpdateResponse
import javax.inject.Inject
import io.socket.client.Socket
import io.socket.emitter.Emitter
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import org.json.JSONObject

class SocketService @Inject constructor(val socket:Socket) {
    private var isConnected = false

    fun connect() {
        if(!isConnected) {
            socket.connect()
            isConnected = true
        }
    }

    fun disconnect() {
        socket.disconnect()
        isConnected = false
    }

    fun Socket.emitJson(event: String, vararg pairs : Pair<String, Any>){
        val json = JSONObject().apply {
            pairs.forEach { (key,value)->
             put(key,value)
            }
        }
        this.emit(event,json)

    }

    fun joinRoomEvent(
        roomId : String,
        userId : String,
        username : String,
        difficulty : String,
        language : String) {
      socket.emitJson(event = "joinRoom",
          "roomId" to roomId,
          "userId" to userId,
          "username" to username,
          "difficulty" to difficulty,
          "language" to language
      )
    }

    fun readyEvent(
        roomId : String,
        userId : String,
        difficulty : String,
        language : String
    ) {
        socket.emitJson("ready",
            "roomId" to roomId,
            "userId" to userId,
            "difficulty" to difficulty,
            "language" to language
        )
    }

    fun unReadyEvent(
        roomId : String,
        userId : String
    )
    {
        socket.emitJson("unReady",
            "roomId" to roomId,
            "userId" to userId
        )
    }

    fun leaveRoomEvent(
        roomId : String,
        userId : String
    )
    {
       socket.emitJson("leaveRoom",
           "roomId" to roomId,
                    "userId" to userId
       )
    }

    fun guessLetterEvent(
        roomId : String,
        userId : String,
        letter : String
    )
    {
        socket.emitJson("guessLetter",
            "roomId" to roomId,
            "userId" to userId,
            "letter" to letter)
    }

    fun guessWordEvent(
        roomId : String,
        userId : String,
        guess : String
    )
    {
       socket.emitJson("guessWord",
           "roomId" to roomId,
           "userId" to userId,
           "guess" to guess)
    }

    fun observeRoomUpdates(): Flow<RoomUpdateResponse> = callbackFlow {
        val listener = Emitter.Listener { args ->
            val json = args[0] as JSONObject
            val update = RoomUpdateResponse(
                roomId = json.getString("roomId"),
                userId = json.getString("userId"),
                action = json.getString("action")
            )
            trySend(update)
        }

        socket.on("roomUpdate", listener)
        awaitClose {
            socket.off("roomUpdate", listener)
        }
    }
}