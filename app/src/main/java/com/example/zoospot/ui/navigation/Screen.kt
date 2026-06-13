package com.example.zoospot.ui.navigation

sealed class Screen(val route: String) {

    object Splash : Screen("splash")

    object Login : Screen("login")

    object Register : Screen("register")

    object Home : Screen("home")

    object AddSighting : Screen("add_sighting")

    object Album : Screen("album")

    object Preferences : Screen("preferences")

    object Map : Screen("map")

    object TakePhoto : Screen("take_photo")

    object UploadPhoto : Screen("upload_photo")
}