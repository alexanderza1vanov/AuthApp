package com.example.authapp.domain.model

data class AuthUser(
    val id: Int,
    val username: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val image: String,
    val token: String
)