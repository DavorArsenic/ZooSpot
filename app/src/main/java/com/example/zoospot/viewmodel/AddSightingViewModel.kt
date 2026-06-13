package com.example.zoospot.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zoospot.data.model.AnimalSighting
import com.example.zoospot.data.repository.SightingRepository
import com.example.zoospot.utils.NotificationGenerator
import kotlinx.coroutines.launch
import java.util.UUID
import androidx.work.OneTimeWorkRequestBuilder
import com.example.zoospot.workers.NotificationWorker

class AddSightingViewModel : ViewModel() {

    var saveSuccess by mutableStateOf(false)
        private set
    private val repository = SightingRepository()

    fun saveSighting(
        animalName: String,
        notes: String,
        latitude: Double,
        longitude: Double,
        imageBase64: String,
        userId: String,
        locationName: String
    ) {

        val sighting = AnimalSighting(
            id = UUID.randomUUID().toString(),
            animalName = animalName,
            notes = notes,
            latitude = latitude,
            longitude = longitude,
            imageBase64 = imageBase64,
            userId = userId,
            locationName = locationName
        )

        viewModelScope.launch {

            val result = repository.saveSighting(sighting)

            NotificationGenerator()
                .generateNotifications(
                    sighting
                )

            val workRequest =

                OneTimeWorkRequestBuilder<
                        NotificationWorker
                        >().build()

            saveSuccess = result.isSuccess


        }
    }
}