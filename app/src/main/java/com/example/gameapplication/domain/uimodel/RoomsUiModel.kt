package com.example.gameapplication.domain.uimodel

data class RoomsUiModel(
    val roomId: String,
    val roomName: String,
    val createdAt: String,
    val difficulty: String,
    val language: String,
    val maxPlayers: Int,
    val playerCount: Int,
    val status: String,
    val hasWinner: Boolean,
    val winner: String,
    val word: String,
    val wrongGuesses: Int
) {

    companion object{
        fun getMockRooms(): List<RoomsUiModel> {
            return listOf(
                RoomsUiModel(
                    roomId = "room_1",
                    roomName = "Room 1",
                    createdAt = "2h ago",
                    difficulty = "Easy",
                    language = "En",
                    maxPlayers = 4,
                    playerCount = 2,
                    status = "WAITING",
                    hasWinner = false,
                    winner = "",
                    word = "",
                    wrongGuesses = 0
                ),
                RoomsUiModel(
                    roomId = "room_2",
                    roomName = "Room 2",
                    createdAt = "57m ago",
                    difficulty = "Medium",
                    language = "En",
                    maxPlayers = 6,
                    playerCount = 3,
                    status = "PLAYING",
                    hasWinner = false,
                    winner = "",
                    word = "KOTLIN",
                    wrongGuesses = 2
                ),
                RoomsUiModel(
                    roomId = "room_3",
                    roomName = "Room 3",
                    createdAt = "10s ago",
                    difficulty = "Hard",
                    language = "En",
                    maxPlayers = 4,
                    playerCount = 4,
                    status = "FULL",
                    hasWinner = false,
                    winner = "",
                    word = "",
                    wrongGuesses = 0
                ),
                RoomsUiModel(
                    roomId = "room_4",
                    roomName = "Code Masters",
                    createdAt = "1d ago",
                    difficulty = "Medium",
                    language = "Aze",
                    maxPlayers = 5,
                    playerCount = 1,
                    status = "WAITING",
                    hasWinner = true,
                    winner = "Guest_pyo005df",
                    word = "ANDROID",
                    wrongGuesses = 4
                )
            )
        }
    }
}
