package com.example.gameapplication.domain

import javax.inject.Inject
import javax.inject.Singleton


data class UserSession(
    val userId : String,
    val userName : String,
    val isGuest : Boolean
)

@Singleton
class SessionManager @Inject constructor() {
    var currentUser : UserSession ?= null
}