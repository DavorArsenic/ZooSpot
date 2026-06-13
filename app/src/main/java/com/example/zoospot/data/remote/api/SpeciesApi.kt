package com.example.zoospot.data.remote.api

import com.example.zoospot.data.remote.dto.SearchResponse
import com.example.zoospot.data.remote.dto.SpeciesResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface SpeciesApi {

    @GET("species/match")
    suspend fun getSpeciesInfo(
        @Query("name")
        animalName: String
    ): SpeciesResponse

    @GET("species/search")
    suspend fun searchSpecies(
        @Query("q")
        query: String
    ): SearchResponse
}