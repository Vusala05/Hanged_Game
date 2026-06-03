package com.example.gameapplication.presentation.dashboard.game.util

enum class KeyboardKeyStatus {
    DEFAULT,
    CORRECT,
    WRONG
}

data class KeyboardKey(
    var char : String,
    var keyboardKeyStatus: KeyboardKeyStatus = KeyboardKeyStatus.DEFAULT
)