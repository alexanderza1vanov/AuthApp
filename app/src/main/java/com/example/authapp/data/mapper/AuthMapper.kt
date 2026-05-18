package com.example.authapp.data.mapper

import com.example.authapp.data.remote.dto.LoginResponseDto
import com.example.authapp.data.remote.dto.UserDto
import com.example.authapp.domain.model.AuthUser
import com.example.authapp.domain.model.User

fun LoginResponseDto.toDomain(): AuthUser {
    return AuthUser(
        id = id,
        username = username,
        firstName = firstName,
        lastName = lastName,
        email = email,
        image = image,
        token = token
    )
}

fun UserDto.toDomain(): User {
    return User(
        id = id,
        firstName = firstName,
        lastName = lastName,
        username = username,
        email = email,
        image = image,
        phone = phone,
        age = age,
        gender = gender
    )
}