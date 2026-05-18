package com.example.authapp.domain.model

data class User(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val username: String,
    val email: String,
    val image: String,
    val phone: String,
    val age: Int,
    val gender: String
)