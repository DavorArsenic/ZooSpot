package com.example.zoospot.ui.auth

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.IconButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.zoospot.viewmodel.AuthViewModel
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import com.example.zoospot.R
import com.example.zoospot.ui.components.ZooSpotButton
import com.example.zoospot.ui.components.ZooSpotScreen
import com.example.zoospot.ui.components.ZooSpotTextField
import com.example.zoospot.ui.components.ZooSpotTitle

@Composable
fun RegisterScreen(
    authViewModel: AuthViewModel = viewModel(),
    onNavigateToLogin: () -> Unit
) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    val context = LocalContext.current

    ZooSpotScreen(centered = true) {

        Spacer(modifier = Modifier.height(30.dp))

        Image(
            painter = painterResource(
                R.drawable.logo1
            ),
            contentDescription = null,
            modifier = Modifier
                .size(300.dp)
                .align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(8.dp))

        ZooSpotTitle(
            title = "ZooSpot",
            subtitle = "Wildlife Tracking App"
        )

        Spacer(modifier = Modifier.height(16.dp))

        ZooSpotTextField(
            value = email,
            onValueChange = { email = it },
            label = "Email"
        )

        Spacer(modifier = Modifier.height(2.dp))

        ZooSpotTextField(
            value = password,
            onValueChange = {
                password = it
            },
            label = "Password",

            visualTransformation =
                if (passwordVisible)
                    VisualTransformation.None
                else
                    PasswordVisualTransformation(),

            trailingIcon = {

                IconButton(
                    onClick = {
                        passwordVisible =
                            !passwordVisible
                    }
                ) {

                    Icon(
                        imageVector =
                            if (passwordVisible)
                                Icons.Default.Visibility
                            else
                                Icons.Default.VisibilityOff,
                        contentDescription = null
                    )
                }
            }
        )
        LaunchedEffect(authViewModel.errorMessage) {

            authViewModel.errorMessage?.let {

                Toast.makeText(
                    context,
                    it,
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        LaunchedEffect(authViewModel.successMessage) {

            authViewModel.successMessage?.let {

                Toast.makeText(
                    context,
                    it,
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        ZooSpotButton(
            text = "Register new account",
            onClick = {
                authViewModel.register(
                    email,
                    password
                )
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        ZooSpotButton(
            text = "Login",
            onClick = onNavigateToLogin
        )
    }
}
