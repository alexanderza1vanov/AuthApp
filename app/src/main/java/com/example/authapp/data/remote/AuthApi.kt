package com.example.authapp.data.remote

import com.example.authapp.data.remote.dto.LoginRequestDto
import com.example.authapp.data.remote.dto.LoginResponseDto
import com.example.authapp.data.remote.dto.UserDto
import com.example.authapp.data.remote.dto.UsersResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class AuthApi(
    private val client: HttpClient
) {

    suspend fun login(
        username: String,
        password: String
    ): LoginResponseDto {
        return client.post("/auth/login") {
            contentType(ContentType.Application.Json)
            setBody(
                LoginRequestDto(
                    username = username,
                    password = password
                )
            )
        }.body()
    }

    suspend fun getUsers(token: String): UsersResponseDto {
        return client.get("/users") {
            bearerAuth(token)
        }.body()
    }

    suspend fun getUserById(
        id: Int,
        token: String
    ): UserDto {
        return client.get("/users/$id") {
            bearerAuth(token)
        }.body()
    }
}