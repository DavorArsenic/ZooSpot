package com.example.zoospot.utils

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import com.google.android.gms.location.LocationServices
import com.google.android.gms.tasks.CancellationTokenSource
import com.google.android.gms.location.Priority

class LocationHelper(
    private val context: Context
) {

    private val fusedLocationClient =
        LocationServices.getFusedLocationProviderClient(context)

    @SuppressLint("MissingPermission")
    fun getCurrentLocation(
        onLocationReceived: (Double, Double) -> Unit
    ) {

        Log.d("ZooSpot", "Requesting current location")

        val cancellationTokenSource = CancellationTokenSource()

        fusedLocationClient.getCurrentLocation(
            Priority.PRIORITY_HIGH_ACCURACY,
            cancellationTokenSource.token
        )
            .addOnSuccessListener { location ->

                if (location == null) {

                    Log.d(
                        "ZooSpot",
                        "Current location is NULL"
                    )

                } else {

                    Log.d(
                        "ZooSpot",
                        "Lat=${location.latitude} Lon=${location.longitude}"
                    )

                    onLocationReceived(
                        location.latitude,
                        location.longitude
                    )
                }
            }
            .addOnFailureListener {

                Log.d(
                    "ZooSpot",
                    "Location error: ${it.message}"
                )
            }
    }
}