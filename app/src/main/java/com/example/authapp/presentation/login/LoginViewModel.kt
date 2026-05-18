package com.example.authapp.presentation.login

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.authapp.data.local.TokenDataStore
import com.example.authapp.data.remote.AuthApi
import com.example.authapp.data.remote.AuthClient
import com.example.authapp.data.repository.AuthRepositoryImpl
import com.example.authapp.domain.usecase.LoginUseCase
import com.example.authapp.domain.usecase.SaveTokenUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository = AuthRepositoryImpl(
        api = AuthApi(AuthClient.client),
        tokenDataStore = TokenDataStore(application)
    )

    private val loginUseCase = LoginUseCase(repository)
    private val saveTokenUseCase = SaveTokenUseCase(repository)

    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    private val _username = MutableStateFlow("emilys")
    val username: StateFlow<String> = _username.asStateFlow()

    private val _password = MutableStateFlow("emilyspass")
    val password: StateFlow<String> = _password.asStateFlow()

    fun onUsernameChange(value: String) {
        _username.value = value
    }

    fun onPasswordChange(value: String) {
        _password.value = value
    }

    fun login() {
        viewModelScope.launch {
            _uiState.value = LoginUiState.Loading

            try {
                val user = loginUseCase(
                    username = _username.value.trim(),
                    password = _password.value
                )

                saveTokenUseCase(user.token)
                _uiState.value = LoginUiState.Success
            } catch (e: Exception) {
                _uiState.value = LoginUiState.Error(
                    message = "Ошибка входа. Проверьте логин, пароль или интернет."
                )
            }
        }
    }

    fun resetState() {
        _uiState.value = LoginUiState.Idle
    }
}