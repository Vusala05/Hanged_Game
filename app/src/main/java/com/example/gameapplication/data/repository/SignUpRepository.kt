package com.example.gameapplication.data.repository

import com.example.gameapplication.data.core.ContentState

interface SignUpRepository {
    suspend fun signUpAsAuth (email : String, password : String, username : String ) : ContentState<Unit>

}