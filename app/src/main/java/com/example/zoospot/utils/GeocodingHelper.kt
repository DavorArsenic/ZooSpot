package com.example.zoospot.utils

import android.content.Context
import android.location.Geocoder
import java.util.Locale

class GeocodingHelper(
    private val context: Context
) {

    fun getCoordinatesFromName(
        locationName: String,
        onResult: (Double, Double) -> Unit
    ) {

        val geocoder =
            Geocoder(
                context,
                Locale.getDefault()
            )

        val addresses =
            geocoder.getFromLocationName(
                locationName,
                1
            )

        if (!addresses.isNullOrEmpty()) {

            val address =
                addresses.first()

            onResult(
                address.latitude,
                address.longitude
            )
        }
    }
}