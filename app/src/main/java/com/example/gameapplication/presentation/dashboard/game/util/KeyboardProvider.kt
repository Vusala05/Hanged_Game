package com.example.gameapplication.presentation.dashboard.game.util

object KeyboardProvider {

    val azKeyboard = listOf(
        listOf("Q", "Ü", "E", "R", "T", "Y", "U", "İ", "O", "P"),
        listOf("A", "S", "D", "F", "G", "H", "J", "K", "L", "Z"),
        listOf("X", "C", "V", "B", "N", "M", "Ö", "Ğ", "I", "Ə"),
        listOf("Ç", "Ş")
    )
    val enKeyboard = listOf(
        listOf("Q", "W", "E", "R", "T", "Y", "U", "I", "O", "P"),
        listOf("A", "S", "D", "F", "G", "H", "J", "K", "L", "Z"),
        listOf("X", "C", "V", "B", "N", "M")
    )

    fun getInitialDefaultKeyBoard (language : String) : List<List<KeyboardKey>> {
     val layout = if(language.lowercase() == "en") enKeyboard else azKeyboard
        return layout.map { row ->
            row.map { char ->
                KeyboardKey(char = char)
            }
        }
    }
}