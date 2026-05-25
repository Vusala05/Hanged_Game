package com.example.gameapplication.data.repository

import com.example.gameapplication.data.core.ContentState

interface SignInRepository {
   suspend fun signIn (email : String, password : String) : ContentState<Unit>

   suspend fun signInAsGuest () : ContentState<Unit>


}