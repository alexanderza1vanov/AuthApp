package com.example.authapp.data.repository

import com.example.authapp.data.local.TokenDataStore
import com.example.authapp.data.mapper.toDomain
import com.example.authapp.data.remote.AuthApi
import com.example.authapp.domain.model.AuthUser
import com.example.authapp.domain.model.User
import com.example.authapp.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow

class AuthRepositoryImpl(
    private val api: AuthApi,
    private val tokenDataStore: TokenDataStore
) : AuthRepository {

    override suspend fun login(
        username: String,
        password: String
    ): AuthUser {
        return api.login(
            username = username,
            password = password
        ).toDomain()
    }

    override suspend fun getUsers(token: String): List<User> {
        return api.getUsers(token)
            .users
            .map { it.toDomain() }
    }

    override suspend fun getUserById(
        id: Int,
        token: String
    ): User {
        return api.getUserById(
            id = id,
            token = token
        ).toDomain()
    }

    override suspend fun saveToken(token: String) {
        tokenDataStore.saveToken(token)
    }

    override fun getToken(): Flow<String?> {
        return tokenDataStore.tokenFlow
    }

    override suspend fun logout() {
        tokenDataStore.clearToken()
    }
}