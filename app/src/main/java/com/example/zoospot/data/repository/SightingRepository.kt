package com.example.zoospot.data.repository

import com.example.zoospot.data.model.AnimalSighting
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class SightingRepository {

    private val firestore = FirebaseFirestore.getInstance()

    suspend fun saveSighting(
        sighting: AnimalSighting
    ): Result<Unit> {

        return try {

            firestore
                .collection("sightings")
                .document(sighting.id)
                .set(sighting)
                .await()

            Result.success(Unit)

        } catch (e: Exception) {

            Result.failure(e)
        }
    }

    suspend fun getSightings(): List<AnimalSighting> {

        return try {

            firestore
                .collection("sightings")
                .get()
                .await()
                .toObjects(AnimalSighting::class.java)

        } catch (e: Exception) {

            emptyList()
        }
    }

    suspend fun getUserSightings(
        userId: String
    ): List<AnimalSighting> {

        return try {

            firestore
                .collection("sightings")
                .whereEqualTo(
                    "userId",
                    userId
                )
                .get()
                .await()
                .toObjects(
                    AnimalSighting::class.java
                )
                .sortedByDescending {
                    it.timestamp
                }

        } catch (e: Exception) {

            emptyList()
        }
    }

    suspend fun deleteSighting(
        sightingId: String
    ): Result<Unit> {

        return try {

            firestore
                .collection("sightings")
                .document(sightingId)
                .delete()
                .await()

            Result.success(Unit)

        } catch (e: Exception) {

            Result.failure(e)
        }
    }
}