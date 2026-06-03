package com.example.gameapplication.domain

import com.example.gameapplication.data.model.UserInfoModel
import com.example.gameapplication.data.repository.UserInfoRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton


/*data class UserSession(
    val userId : String,
    val userName : String,
    val isGuest : Boolean
)*/

@Singleton
class SessionManager @Inject constructor(
    private val userInfoRepository: UserInfoRepository
) {
    suspend fun setUserInfo (userName : String, userId : String) {
        val user = UserInfoModel(userName = userName, userId = userId)
        userInfoRepository.addUserInfo(user)
    }

    fun observeUserInfo () : Flow<UserInfoModel?>{
        return userInfoRepository.observeUserInfo()
    }

    suspend fun clearUserInfo (){
       userInfoRepository.clearUserInfo()
    }
}