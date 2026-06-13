package com.example.zoospot.data.remote.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    val api: SpeciesApi by lazy {

        Retrofit.Builder()
            .baseUrl("https://api.gbif.org/v1/")
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
            .create(SpeciesApi::class.java)
    }
}