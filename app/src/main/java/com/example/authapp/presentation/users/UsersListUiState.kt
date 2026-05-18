package com.example.authapp.presentation.users

import com.example.authapp.domain.model.User

sealed interface UsersListUiState {
    data object Loading : UsersListUiState
    data class Success(val users: List<User>) : UsersListUiState
    data class Error(val message: String) : UsersListUiState
}