package com.example.gameapplication.domain.usecases

import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.data.repository.SignUpRepository
import javax.inject.Inject

class SignUpUseCase @Inject constructor(private val repository: SignUpRepository) {
    suspend operator fun invoke(email: String, password: String,username: String) : ContentState<Unit> =
        repository.signUpAsAuth(email, password,username)

}