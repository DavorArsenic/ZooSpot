package com.example.zoospot.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zoospot.data.model.User
import com.example.zoospot.data.repository.PreferencesRepository
import kotlinx.coroutines.launch
import android.util.Log

class PreferencesViewModel : ViewModel() {

    private val repository =
        PreferencesRepository()

    var user by mutableStateOf<User?>(null)
        private set

    fun loadUser(
        uid: String
    ) {

        viewModelScope.launch {

            user =
                repository.getUser(uid)
            Log.d(
                "ZooSpot",
                "Loaded radius = ${user?.notificationRadiusKm}"
            )
        }
    }

    fun addAnimal(
        animal: String
    ) {

        val currentUser =
            user ?: return

        val updatedUser =
            currentUser.copy(
                trackedAnimals =
                    currentUser.trackedAnimals + animal
            )

        user = updatedUser

        viewModelScope.launch {

            repository.updateUser(
                updatedUser
            )
        }
    }

    fun removeAnimal(
        animal: String
    ) {

        val currentUser =
            user ?: return

        val updatedUser =
            currentUser.copy(
                trackedAnimals =
                    currentUser.trackedAnimals
                        .filterNot {
                            it == animal
                        }
            )

        user = updatedUser

        viewModelScope.launch {

            repository.updateUser(
                updatedUser
            )
        }
    }

    fun saveHomeLocation(
        latitude: Double,
        longitude: Double
    ) {

        val currentUser =
            user ?: return

        val updatedUser =
            currentUser.copy(
                homeLatitude = latitude,
                homeLongitude = longitude
            )

        user = updatedUser

        viewModelScope.launch {

            repository.updateUser(
                updatedUser
            )
        }
    }
    fun saveNotificationRadius(
        radius: Int
    ) {

        val currentUser =
            user ?: return

        val updatedUser =
            currentUser.copy(
                notificationRadiusKm = radius
            )

        viewModelScope.launch {

            repository.updateUser(
                updatedUser
            )

            user = updatedUser
        }

        Log.d(
            "ZooSpot",
            "Saving radius = $radius"
        )
    }
}