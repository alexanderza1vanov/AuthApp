package com.example.authapp.presentation.users

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.authapp.data.local.TokenDataStore
import com.example.authapp.data.remote.AuthApi
import com.example.authapp.data.remote.AuthClient
import com.example.authapp.data.repository.AuthRepositoryImpl
import com.example.authapp.domain.usecase.GetTokenUseCase
import com.example.authapp.domain.usecase.GetUsersUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

class UsersListViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository = AuthRepositoryImpl(
        api = AuthApi(AuthClient.client),
        tokenDataStore = TokenDataStore(application)
    )

    private val getUsersUseCase = GetUsersUseCase(repository)
    private val getTokenUseCase = GetTokenUseCase(repository)

    private val _uiState = MutableStateFlow<UsersListUiState>(UsersListUiState.Loading)
    val uiState: StateFlow<UsersListUiState> = _uiState.asStateFlow()

    init {
        loadUsers()
    }

    fun loadUsers() {
        viewModelScope.launch {
            _uiState.value = UsersListUiState.Loading

            try {
                val token = getTokenUseCase().firstOrNull()

                if (token.isNullOrBlank()) {
                    _uiState.value = UsersListUiState.Error("Токен не найден. Войдите заново.")
                    return@launch
                }

                val users = getUsersUseCase(token)
                _uiState.value = UsersListUiState.Success(users)
            } catch (e: Exception) {
                _uiState.value = UsersListUiState.Error(
                    message = "Не удалось загрузить пользователей."
                )
            }
        }
    }
}