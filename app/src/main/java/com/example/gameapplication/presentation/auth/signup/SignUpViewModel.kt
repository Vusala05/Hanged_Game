package com.example.gameapplication.presentation.auth.signup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.domain.usecases.SignUpUseCase
import com.example.gameapplication.domain.usecases.SignInAsGuestUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class SignUpViewModel @Inject constructor(
    val signUpAsAuth: SignUpUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow(SignUpContract.State())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<SignUpContract.Effect>()
    val effect = _effect.asSharedFlow()

    fun onIntent(intent: SignUpContract.Intent){
        when(intent){
            is SignUpContract.Intent.SetEmail -> {
                _state.update { it.copy(email = intent.email) }
            }
            is SignUpContract.Intent.SetPassword -> {
                _state.update { it.copy(password = intent.password) }
            }
            is SignUpContract.Intent.SetUsername -> {
                _state.update { it.copy(username = intent.username) }
            }
            is SignUpContract.Intent.Submit -> {
                onSubmitWithAuth()
            }

    }



    }
   private fun onSubmitWithAuth(){
        _state.update { it.copy(isLoading = true) }
        viewModelScope.launch {

            when (val res = signUpAsAuth(_state.value.email, _state.value.password,_state.value.username)) {
                is ContentState.Error<*> -> {
                    _state.update { it.copy(isLoading = false) }
                    _effect.emit(SignUpContract.Effect.ShowError(res.message))

                }

                is ContentState.Success<*> -> {
                    _state.update { it.copy(isLoading = false) }
                    _effect.emit(SignUpContract.Effect.NavigateHome)
                }
            }

        }
    }



}
