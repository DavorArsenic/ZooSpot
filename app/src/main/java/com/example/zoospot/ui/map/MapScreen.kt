package com.example.zoospot.ui.map

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.zoospot.viewmodel.MapViewModel
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.asImageBitmap
import com.example.zoospot.utils.ImageUtils
import android.graphics.drawable.BitmapDrawable
import androidx.compose.foundation.layout.fillMaxWidth
import com.example.zoospot.ui.components.ZooSpotBackground
import com.google.firebase.auth.FirebaseAuth

@Composable
fun MapScreen(
    onBack: () -> Unit,
    viewModel: MapViewModel = viewModel()
) {

    val context = LocalContext.current

    Configuration.getInstance().userAgentValue =
        context.packageName

    var selectedSighting by remember {
        mutableStateOf<com.example.zoospot.data.model.AnimalSighting?>(null)
    }

    LaunchedEffect(Unit) {

        viewModel.loadSightings()

        val userId =
            FirebaseAuth.getInstance()
                .currentUser
                ?.uid

        if (userId != null) {

            viewModel.loadHomeLocation(
                userId
            )
        }
    }

    ZooSpotBackground {

            Column(
                modifier = Modifier.fillMaxSize()
            ) {

                AndroidView(

                    modifier = Modifier.weight(1f),

                    factory = {

                        MapView(context).apply {

                            setTileSource(
                                TileSourceFactory.MAPNIK
                            )

                            setMultiTouchControls(true)
                        }
                    },

                    update = { mapView ->

                        val userLocation =
                            GeoPoint(
                                viewModel.homeLatitude,
                                viewModel.homeLongitude
                            )

                        mapView.controller.setZoom(15.0)

                        mapView.controller.setCenter(
                            userLocation
                        )

                        mapView.overlays.clear()

                        val marker = Marker(mapView)

                        marker.position = userLocation

                        marker.title = "You are here"

                        mapView.overlays.add(marker)

                        mapView.invalidate()

                        viewModel.sightings.forEach { sighting ->

                            val sightingMarker = Marker(mapView)

                            sightingMarker.position =
                                GeoPoint(
                                    sighting.latitude,
                                    sighting.longitude
                                )

                            sightingMarker.title =
                                sighting.animalName

                            sightingMarker.subDescription =
                                sighting.notes

                            sightingMarker.setOnMarkerClickListener { marker, _ ->

                                selectedSighting = sighting

                                true
                            }

                            if (sighting.imageBase64.isNotBlank()) {

                                val bitmap =
                                    ImageUtils.base64ToBitmap(
                                        sighting.imageBase64
                                    )

                                val markerBitmap =
                                    ImageUtils.createMarkerBitmap(
                                        bitmap
                                    )

                                sightingMarker.icon =
                                    BitmapDrawable(
                                        context.resources,
                                        markerBitmap
                                    )
                                sightingMarker.setAnchor(
                                    Marker.ANCHOR_CENTER,
                                    Marker.ANCHOR_BOTTOM
                                )
                            }

                            mapView.overlays.add(sightingMarker)
                        }
                    }
                )

                selectedSighting?.let { sighting ->

                    AlertDialog(

                        onDismissRequest = {
                            selectedSighting = null
                        },

                        title = {
                            Text(sighting.animalName)
                        },

                        text = {

                            Column {

                                if (sighting.imageBase64.isNotBlank()) {

                                    val bitmap =
                                        ImageUtils.base64ToBitmap(
                                            sighting.imageBase64
                                        )

                                    Image(
                                        bitmap = bitmap.asImageBitmap(),
                                        contentDescription = null
                                    )
                                }

                                Text(sighting.notes)

                                Text(
                                    "Lat: ${sighting.latitude}"
                                )

                                Text(
                                    "Lon: ${sighting.longitude}"
                                )
                            }
                        },

                        confirmButton = {

                            TextButton(
                                onClick = {
                                    selectedSighting = null
                                }
                            ) {
                                Text("Close")
                            }
                        }
                    )
                }

                Button(
                    modifier = Modifier.padding(16.dp)
                        .fillMaxWidth(),
                    onClick = onBack
                ) {
                    Text("Back")
                }
            }
    }
}