package com.example.gameapplication.data.model.local

import android.content.Context
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore

val Context.dataStore by preferencesDataStore(
    name = "userInfo"
)
val USER_INFO_KEY = stringPreferencesKey("user_info_key")
