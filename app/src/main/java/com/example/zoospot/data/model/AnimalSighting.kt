package com.example.zoospot.data.model

data class AnimalSighting(
    val id: String = "",
    val animalName: String = "",
    val notes: String = "",
    val imageUrl: String = "",
    val imageBase64: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val timestamp: Long = System.currentTimeMillis(),
    val userId: String = "",
    val locationName: String = ""
)