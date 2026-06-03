package com.example.gameapplication.data.repository

import com.example.gameapplication.data.model.UserInfoModel
import kotlinx.coroutines.flow.Flow



interface UserInfoRepository {

    suspend fun addUserInfo(userInfoModel: UserInfoModel)

    fun observeUserInfo() : Flow<UserInfoModel?>

    suspend fun clearUserInfo()
}