package com.example.authapp.domain.usecase

import com.example.authapp.domain.repository.AuthRepository

class SaveTokenUseCase(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(token: String) {
        repository.saveToken(token)
    }
}