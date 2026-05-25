package com.example.gameapplication.presentation.dashboard.room.util


enum class DifficultyLevel(
   val text: String,
   val description: String
) {
    EASY("Easy", "Simple words, more time"),
    MEDIUM("Medium", "Moderate challenge"),
    HARD("Hard", "Complex words, less time");

    companion object{

        fun getLevelFromString ( levelString : String ) : DifficultyLevel{
            return entries.find { it.text == levelString } ?: EASY
        }
    }
}
