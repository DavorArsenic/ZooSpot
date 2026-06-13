package com.example.zoospot.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zoospot.data.repository.AuthRepository
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    private val repository = AuthRepository()

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var loginSuccess by mutableStateOf(false)
        private set

    var successMessage by mutableStateOf<String?>(null)
        private set

    fun login(
        email: String,
        password: String
    ) {
        loginSuccess = false
        registerSuccess = false

        viewModelScope.launch {

            val result =
                repository.login(
                    email,
                    password
                )

            if (result.success) {

                loginSuccess = true

                errorMessage = null

            } else {

                errorMessage =
                    result.message
            }
        }
    }

    var registerSuccess by mutableStateOf(false)
        private set

    fun register(
        email: String,
        password: String
    ) {
        loginSuccess = false
        registerSuccess = false

        viewModelScope.launch {

            val result =
                repository.register(
                    email,
                    password
                )

            if (result.success) {

                registerSuccess = true

                successMessage =
                    result.message

                errorMessage = null

            } else {

                errorMessage =
                    result.message
            }
        }
    }
}