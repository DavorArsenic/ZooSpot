package com.example.zoospot.utils

import com.example.zoospot.data.model.AnimalSighting
import com.example.zoospot.data.model.Notification
import com.example.zoospot.data.repository.NotificationRepository
import com.example.zoospot.data.repository.PreferencesRepository
import java.util.UUID
import android.util.Log

class NotificationGenerator {

    private val preferencesRepository =
        PreferencesRepository()

    private val notificationRepository =
        NotificationRepository()

    suspend fun generateNotifications(
        sighting: AnimalSighting
    ) {

        Log.d(
            "ZooSpot",
            "Generating notifications..."
        )

        val users =
            preferencesRepository.getAllUsers()

        users.forEach { user ->

            Log.d(
                "ZooSpot",
                "Checking user ${user.email}"
            )

            if (
                user.uid == sighting.userId
            ) return@forEach

            if (
                sighting.animalName
                !in user.trackedAnimals
            ) return@forEach

            val distance =
                DistanceHelper.distanceKm(
                    sighting.latitude,
                    sighting.longitude,
                    user.homeLatitude,
                    user.homeLongitude
                )

            if (
                distance >
                user.notificationRadiusKm
            ) return@forEach

            Log.d(
                "ZooSpot",
                "Creating notification for ${user.email}"
            )

            notificationRepository
                .createNotification(

                    Notification(

                        id =
                            UUID.randomUUID()
                                .toString(),

                        userId =
                            user.uid,

                        title =
                            sighting.animalName,

                        message =
                            "${sighting.animalName} spotted ${distance.toInt()} km from home location"
                    )
                )
        }
    }
}