package com.example.gameapplication.presentation.dashboard.game.util

data class LetterNotification(
    val guessedBy : String? = "",
    val guessedLetter : String? = "",
    val correct : Boolean
)