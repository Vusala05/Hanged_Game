package com.example.gameapplication.domain.usecases

import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.data.repository.SignInRepository
import javax.inject.Inject

class SignInAsGuestUseCase @Inject constructor(private val repository: SignInRepository) {
        suspend operator fun invoke() : ContentState<Unit> =
            repository.signInAsGuest()

    }
