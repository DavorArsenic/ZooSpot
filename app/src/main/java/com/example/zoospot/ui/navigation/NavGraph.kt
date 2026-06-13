package com.example.zoospot.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.zoospot.ui.album.AlbumScreen
import com.example.zoospot.ui.auth.LoginScreen
import com.example.zoospot.ui.auth.RegisterScreen
import com.example.zoospot.ui.home.HomeScreen
import com.example.zoospot.ui.map.MapScreen
import com.example.zoospot.ui.settings.PreferencesScreen
import com.example.zoospot.ui.sighting.AddSightingScreen
import com.example.zoospot.ui.splash.SplashScreen
import com.example.zoospot.ui.takephoto.TakePhotoScreen
import com.example.zoospot.ui.uploadphoto.UploadPhotoScreen
import com.google.firebase.auth.FirebaseAuth

@Composable
fun ZooSpotNavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {

        composable(Screen.Splash.route) {

            SplashScreen(

                onFinished = {

                    val currentUser =
                        FirebaseAuth
                            .getInstance()
                            .currentUser

                    if (currentUser != null) {

                        navController.navigate(
                            Screen.Home.route
                        ) {

                            popUpTo(
                                Screen.Splash.route
                            ) {
                                inclusive = true
                            }
                        }

                    } else {

                        navController.navigate(
                            Screen.Login.route
                        ) {

                            popUpTo(
                                Screen.Splash.route
                            ) {
                                inclusive = true
                            }
                        }
                    }
                }
            )
        }

        composable(Screen.Login.route) {

            LoginScreen(
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                },
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Screen.Register.route) {

            RegisterScreen(
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Home.route) {

            HomeScreen(

                onTakePhoto = {
                    navController.navigate(Screen.TakePhoto.route)
                },

                        onUploadPhoto = {
                    navController.navigate(Screen.UploadPhoto.route)
                },

                onMap = {
                    navController.navigate(Screen.Map.route)
                },

                onAlbum = {
                    navController.navigate(Screen.Album.route)
                },

                onPreferences = {
                    navController.navigate(Screen.Preferences.route)
                },

                onLogout = {
                    FirebaseAuth.getInstance().signOut()

                    navController.navigate(Screen.Login.route) {
                        popUpTo(0)
                    }
                }
            )
        }

        composable(Screen.AddSighting.route) {
            AddSightingScreen(
                onBack = {
                    navController.popBackStack()
                },

                onSightingSaved = {

                    navController.navigate(
                        Screen.Home.route
                    ) {

                        popUpTo(
                            Screen.Home.route
                        ) {
                            inclusive = false
                        }

                        launchSingleTop = true
                    }
                }
            )
        }

        composable(Screen.Album.route) {
            AlbumScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Preferences.route) {
            PreferencesScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Map.route) {
            MapScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.TakePhoto.route) {

            TakePhotoScreen(

                onPhotoCaptured = {

                    navController.navigate(
                        Screen.AddSighting.route
                    ) {

                        popUpTo(
                            Screen.TakePhoto.route
                        ) {
                            inclusive = true
                        }
                    }
                },

                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.UploadPhoto.route) {

            UploadPhotoScreen(

                onPhotoSelected = {

                    navController.navigate(
                        Screen.AddSighting.route
                    ) {

                        popUpTo(
                            Screen.UploadPhoto.route
                        ) {
                            inclusive = true
                        }
                    }
                },

                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}