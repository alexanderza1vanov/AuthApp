package com.example.authapp.presentation.detail

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.authapp.data.local.TokenDataStore
import com.example.authapp.data.remote.AuthApi
import com.example.authapp.data.remote.AuthClient
import com.example.authapp.data.repository.AuthRepositoryImpl
import com.example.authapp.domain.usecase.GetTokenUseCase
import com.example.authapp.domain.usecase.GetUserDetailUseCase
import com.example.authapp.domain.usecase.LogoutUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

class UserDetailViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository = AuthRepositoryImpl(
        api = AuthApi(AuthClient.client),
        tokenDataStore = TokenDataStore(application)
    )

    private val getUserDetailUseCase = GetUserDetailUseCase(repository)
    private val getTokenUseCase = GetTokenUseCase(repository)
    private val logoutUseCase = LogoutUseCase(repository)

    private val _uiState = MutableStateFlow<UserDetailUiState>(UserDetailUiState.Loading)
    val uiState: StateFlow<UserDetailUiState> = _uiState.asStateFlow()

    fun loadUser(id: Int) {
        viewModelScope.launch {
            _uiState.value = UserDetailUiState.Loading

            try {
                val token = getTokenUseCase().firstOrNull()

                if (token.isNullOrBlank()) {
                    _uiState.value = UserDetailUiState.Error("Токен не найден. Войдите заново.")
                    return@launch
                }

                val user = getUserDetailUseCase(
                    id = id,
                    token = token
                )

                _uiState.value = UserDetailUiState.Success(user)
            } catch (e: Exception) {
                _uiState.value = UserDetailUiState.Error(
                    message = "Не удалось загрузить данные пользователя."
                )
            }
        }
    }

    fun logout(onLogout: () -> Unit) {
        viewModelScope.launch {
            logoutUseCase()
            onLogout()
        }
    }
}