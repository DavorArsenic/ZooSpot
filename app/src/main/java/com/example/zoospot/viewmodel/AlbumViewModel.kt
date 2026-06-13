package com.example.zoospot.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zoospot.data.model.AnimalSighting
import com.example.zoospot.data.repository.SightingRepository
import kotlinx.coroutines.launch

class AlbumViewModel : ViewModel() {

    private val repository = SightingRepository()

    var sightings by mutableStateOf<List<AnimalSighting>>(emptyList())
        private set

    fun loadSightings(
        userId: String
    ) {

        viewModelScope.launch {

            sightings =
                repository.getUserSightings(
                    userId
                )
        }
    }

    fun deleteSighting(
        sightingId: String,
        userId: String
    ) {

        viewModelScope.launch {

            repository.deleteSighting(
                sightingId
            )

            loadSightings(userId)
        }
    }
}