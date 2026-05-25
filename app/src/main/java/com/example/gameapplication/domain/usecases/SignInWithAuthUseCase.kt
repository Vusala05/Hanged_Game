package com.example.gameapplication.domain.usecases

import com.example.gameapplication.data.repository.SignInRepository
import javax.inject.Inject

class SignInWithAuthUseCase @Inject constructor(private val repository: SignInRepository) {
    suspend operator fun invoke(email: String, password: String) =
        repository.signIn(email, password)
}