package com.example.zoospot.data.firebase

import com.example.zoospot.data.model.Notification
import com.example.zoospot.data.model.User
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirestoreManager {

    private val firestore =
        FirebaseFirestore.getInstance()

    suspend fun createUser(
        user: User
    ) {

        firestore
            .collection("users")
            .document(user.uid)
            .set(user)
            .await()
    }

    suspend fun getUser(
        uid: String
    ): User? {

        return firestore
            .collection("users")
            .document(uid)
            .get()
            .await()
            .toObject(User::class.java)
    }

    suspend fun updateUser(
        user: User
    ) {

        firestore
            .collection("users")
            .document(user.uid)
            .set(user)
            .await()
    }

    suspend fun createNotification(
        notification: Notification
    ) {

        firestore
            .collection("notifications")
            .document(notification.id)
            .set(notification)
            .await()
    }

    suspend fun getAllUsers(): List<User> {

        return firestore
            .collection("users")
            .get()
            .await()
            .toObjects(User::class.java)
    }

    suspend fun getNotifications(
        userId: String
    ): List<Notification> {

        return firestore
            .collection("notifications")
            .whereEqualTo(
                "userId",
                userId
            )
            .get()
            .await()
            .toObjects(Notification::class.java)
    }

    suspend fun getUndeliveredNotifications(
        userId: String
    ): List<Notification> {

        return firestore
            .collection("notifications")
            .whereEqualTo(
                "userId",
                userId
            )
            .whereEqualTo(
                "delivered",
                false
            )
            .get()
            .await()
            .toObjects(Notification::class.java)
    }

    suspend fun markNotificationDelivered(
        notificationId: String
    ) {

        firestore
            .collection("notifications")
            .document(notificationId)
            .update(
                "delivered",
                true
            )
            .await()
    }
}