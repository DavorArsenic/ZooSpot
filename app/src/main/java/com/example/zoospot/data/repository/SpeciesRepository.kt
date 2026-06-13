package com.example.zoospot.data.repository

import com.example.zoospot.data.model.SpeciesInfo
import com.example.zoospot.data.remote.api.RetrofitInstance
import com.example.zoospot.data.remote.dto.SpeciesResponse

class SpeciesRepository {

    suspend fun getSpeciesInfo(
        animalName: String
    ): SpeciesInfo {

        return try {

            val searchResponse =
                RetrofitInstance.api
                    .searchSpecies(animalName)

            var matchingSpecies: SpeciesResponse? =
                null

            for (result in searchResponse.results) {

                val scientificName =
                    result.scientificName
                        ?: continue

                val species =
                    RetrofitInstance.api
                        .getSpeciesInfo(
                            scientificName
                        )

                if (
                    species.kingdom.equals(
                        "Animalia",
                        ignoreCase = true
                    )
                ) {

                    matchingSpecies = species
                    break
                }
            }

            matchingSpecies?.let {

                SpeciesInfo(
                    scientificName =
                        it.scientificName ?: "",

                    kingdom =
                        it.kingdom ?: "",

                    family =
                        it.family ?: "",

                    genus =
                        it.genus ?: ""
                )

            } ?: SpeciesInfo(
                scientificName = "",
                kingdom = "",
                family = "",
                genus = ""
            )

        } catch (e: Exception) {

            SpeciesInfo(
                scientificName = "",
                kingdom = "",
                family = "",
                genus = ""
            )
        }
    }
}