package com.example.zoospot.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zoospot.data.model.SpeciesInfo
import com.example.zoospot.data.repository.SpeciesRepository
import kotlinx.coroutines.launch

class SpeciesViewModel : ViewModel() {

    private val repository = SpeciesRepository()

    var speciesInfo by mutableStateOf<SpeciesInfo?>(null)
        private set

    var loading by mutableStateOf(false)
        private set

    fun fetchSpeciesInfo(
        animalName: String
    ) {

        if (animalName.isBlank()) return

        viewModelScope.launch {

            loading = true

            try {

                speciesInfo =
                    repository.getSpeciesInfo(
                        animalName
                    )

            } catch (e: Exception) {

                speciesInfo = null
            }

            loading = false
        }
    }
}