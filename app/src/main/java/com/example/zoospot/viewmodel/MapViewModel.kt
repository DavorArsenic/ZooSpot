package com.example.zoospot.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zoospot.data.model.AnimalSighting
import com.example.zoospot.data.repository.SightingRepository
import kotlinx.coroutines.launch
import com.example.zoospot.data.repository.PreferencesRepository

class MapViewModel : ViewModel() {

    private val repository = SightingRepository()
    var sightings by mutableStateOf<List<AnimalSighting>>(emptyList())
        private set

    private val preferencesRepository = PreferencesRepository()

    var homeLatitude by mutableStateOf(45.5511)
        private set

    var homeLongitude by mutableStateOf(18.6939)
        private set

    fun loadSightings() {

        viewModelScope.launch {

            sightings = repository.getSightings()
        }
    }

    fun loadHomeLocation(
        userId: String
    ) {

        viewModelScope.launch {

            val user =
                preferencesRepository.getUser(
                    userId
                )

            if (user != null) {

                homeLatitude =
                    user.homeLatitude

                homeLongitude =
                    user.homeLongitude
            }
        }
    }
}