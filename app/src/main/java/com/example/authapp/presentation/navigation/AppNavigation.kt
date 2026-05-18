package com.example.authapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.authapp.presentation.detail.UserDetailScreen
import com.example.authapp.presentation.login.LoginScreen
import com.example.authapp.presentation.users.UsersListScreen

private sealed interface Screen {
    data object Login : Screen
    data object Users : Screen
    data class Detail(val userId: Int) : Screen
}

@Composable
fun AppNavigation() {
    val currentScreen = remember {
        mutableStateOf<Screen>(Screen.Login)
    }

    when (val screen = currentScreen.value) {
        Screen.Login -> {
            LoginScreen(
                onLoginSuccess = {
                    currentScreen.value = Screen.Users
                }
            )
        }

        Screen.Users -> {
            UsersListScreen(
                onUserClick = { userId ->
                    currentScreen.value = Screen.Detail(userId)
                }
            )
        }

        is Screen.Detail -> {
            UserDetailScreen(
                userId = screen.userId,
                onBackClick = {
                    currentScreen.value = Screen.Users
                },
                onLogout = {
                    currentScreen.value = Screen.Login
                }
            )
        }
    }
}