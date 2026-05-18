package com.example.authapp.domain.usecase

import com.example.authapp.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow

class GetTokenUseCase(
    private val repository: AuthRepository
) {
    operator fun invoke(): Flow<String?> {
        return repository.getToken()
    }
}