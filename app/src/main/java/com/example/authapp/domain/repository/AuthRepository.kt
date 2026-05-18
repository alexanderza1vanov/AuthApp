package com.example.authapp.domain.repository

import com.example.authapp.domain.model.AuthUser
import com.example.authapp.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {

    suspend fun login(
        username: String,
        password: String
    ): AuthUser

    suspend fun getUsers(token: String): List<User>

    suspend fun getUserById(
        id: Int,
        token: String
    ): User

    suspend fun saveToken(token: String)

    fun getToken(): Flow<String?>

    suspend fun logout()
}