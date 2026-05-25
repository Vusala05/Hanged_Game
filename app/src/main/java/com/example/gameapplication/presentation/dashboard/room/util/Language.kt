package com.example.gameapplication.presentation.dashboard.room.util

enum class Language(val text: String, val languageCode : String ) {
    EN("English","en"),
    AZE("Azerbaijan","aze");

    companion object {

        fun getLanguageFromCode(code: String): Language {
            return entries.find { it.languageCode == code } ?: EN
        }

        fun getLanguageFromIndex(code: Int): Language {
            return entries.find { it.ordinal == code } ?: EN
        }
    }


}