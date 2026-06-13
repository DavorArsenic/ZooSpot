package com.example.zoospot.data.model

data class User(

    val uid: String = "",

    val email: String = "",

    val trackedAnimals: List<String> = emptyList(),

    val homeLatitude: Double = 45.5511,

    val homeLongitude: Double = 18.6939,

    val homeLocationName: String = "",

    val notificationRadiusKm: Int = 25,

    val fcmToken: String = ""
)