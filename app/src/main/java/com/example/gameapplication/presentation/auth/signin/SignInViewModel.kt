package com.example.gameapplication.presentation.auth.signin

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gameapplication.data.core.ContentState
import com.example.gameapplication.domain.usecases.SignInAsGuestUseCase
import com.example.gameapplication.domain.usecases.SignInWithAuthUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class SignInViewModel @Inject constructor(
    val signInUseCase: SignInWithAuthUseCase,
    val signInAsGuestUseCase: SignInAsGuestUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(SignInContract.State())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<SignInContract.Effect>()
    val effect = _effect.asSharedFlow()

    fun onIntent(intent: SignInContract.Intent){
        when(intent){
            is SignInContract.Intent.SetEmail -> {
                _state.update { it.copy(email = intent.email) }
            }
            is SignInContract.Intent.SetPassword -> {
                _state.update { it.copy(password = intent.password) }
            }
            is SignInContract.Intent.Submit -> {
                onSubmitWithAuth()
            }
            is SignInContract.Intent.SubmitWithGuest -> {
                Log.e("GELDI INTENTTT","GELDIIIIII")
                onSubmitAsGuest()
            }
        }
    }

    private fun onSubmitWithAuth(){
        _state.update { it.copy(isSubmitLoading = true) }
        viewModelScope.launch {
            when (val res = signInUseCase(_state.value.email, _state.value.password)) {
                is ContentState.Error<*> -> {
                    _state.update { it.copy(isSubmitLoading = false) }
                    _effect.emit(SignInContract.Effect.ShowError(res.message))

                }

                is ContentState.Success<*> -> {
                    _state.update { it.copy(isSubmitLoading = false) }
                    _effect.emit(SignInContract.Effect.NavigateHome)
                }
            }
        }
    }
    private fun onSubmitAsGuest(){
        _state.update { it.copy(isGuestLoading = true) }
        viewModelScope.launch {
            when (val res = signInAsGuestUseCase()) {
                is ContentState.Error<*> -> {
                    _state.update { it.copy(isGuestLoading = false) }
                    _effect.emit(SignInContract.Effect.ShowError(res.message))
                    Log.e("ERRORRRR", res.message)

                }

                is ContentState.Success<*> -> {
                    _state.update { it.copy(isGuestLoading = false) }
                    _effect.emit(SignInContract.Effect.NavigateHome)
                }
            }
        }
    }

}