package com.example.gameapplication.domain

import com.example.gameapplication.data.model.SocketEventResponse
import kotlinx.coroutines.flow.MutableSharedFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GameSessionHolder @Inject constructor() {
    val pendingPlayers = MutableSharedFlow<SocketEventResponse.GamePlayerJoined>(
        replay = 10
    )
}