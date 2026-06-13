package com.example.zoospot.data.repository

import com.example.zoospot.data.firebase.FirestoreManager
import com.example.zoospot.data.model.User


class PreferencesRepository {

    private val firestoreManager =
        FirestoreManager()

    suspend fun getUser(
        uid: String
    ): User? {

        return firestoreManager.getUser(uid)
    }

    suspend fun updateUser(
        user: User
    ) {

        firestoreManager.updateUser(user)
    }

    suspend fun getAllUsers(): List<User> {

        return firestoreManager.getAllUsers()
    }
}