package com.example.gameapplication.domain.repositoryImpl

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import com.example.gameapplication.data.model.UserInfoModel
import com.example.gameapplication.data.model.local.USER_INFO_KEY
import com.example.gameapplication.data.repository.UserInfoRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json

class UserInfoRepositoryImpl @Inject constructor( val dataStore: DataStore<Preferences>) : UserInfoRepository {
    override suspend fun addUserInfo(userInfoModel: UserInfoModel) {
        dataStore.edit { preferences ->
            val json = Json.encodeToString(userInfoModel)
            preferences[USER_INFO_KEY] = json
        }
    }

    override fun observeUserInfo(): Flow<UserInfoModel?> {
    return dataStore.data.map { preferences ->
        val jsonString = preferences[USER_INFO_KEY]
        if(jsonString!=null){
            Json.decodeFromString<UserInfoModel>(jsonString)
        } else{
            null
        }
    }
    }

    override suspend fun clearUserInfo() {
        dataStore.edit { preferences ->
            preferences.remove(USER_INFO_KEY)
        }
    }
}