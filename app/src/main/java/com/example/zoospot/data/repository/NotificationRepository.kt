package com.example.zoospot.data.repository

import com.example.zoospot.data.firebase.FirestoreManager
import com.example.zoospot.data.model.Notification

class NotificationRepository {

    private val firestoreManager =
        FirestoreManager()

    suspend fun createNotification(
        notification: Notification
    ) {

        firestoreManager.createNotification(
            notification
        )
    }

    suspend fun getNotifications(
        userId: String
    ): List<Notification> {

        return firestoreManager
            .getNotifications(userId)
    }

    suspend fun getUndeliveredNotifications(
        userId: String
    ): List<Notification> {

        return firestoreManager
            .getUndeliveredNotifications(
                userId
            )
    }

    suspend fun markDelivered(
        notificationId: String
    ) {

        firestoreManager
            .markNotificationDelivered(
                notificationId
            )
    }
}