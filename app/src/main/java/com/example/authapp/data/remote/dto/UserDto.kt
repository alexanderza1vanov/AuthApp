package com.example.authapp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val maidenName: String? = null,
    val age: Int,
    val gender: String,
    val email: String,
    val phone: String,
    val username: String,
    val image: String
)