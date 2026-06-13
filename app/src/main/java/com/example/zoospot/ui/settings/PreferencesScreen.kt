package com.example.zoospot.ui.settings

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.zoospot.ui.components.*
import com.example.zoospot.utils.GeocodingHelper
import com.example.zoospot.utils.LocationHelper
import com.example.zoospot.viewmodel.PreferencesViewModel
import com.google.firebase.auth.FirebaseAuth

@Composable
fun PreferencesScreen(
    onBack: () -> Unit,
    viewModel: PreferencesViewModel = viewModel()
) {

    val context = LocalContext.current

    var newAnimal by remember {
        mutableStateOf("")
    }

    var locationName by remember {
        mutableStateOf("")
    }

    val uid =
        FirebaseAuth
            .getInstance()
            .currentUser
            ?.uid

    LaunchedEffect(Unit) {

        uid?.let {
            viewModel.loadUser(it)
        }
    }

    val locationPermissionLauncher =
        rememberLauncherForActivityResult(
            contract =
                ActivityResultContracts.RequestPermission()
        ) { granted ->

            if (granted) {

                val helper =
                    LocationHelper(context)

                helper.getCurrentLocation { lat, lon ->

                    viewModel.saveHomeLocation(
                        lat,
                        lon
                    )
                }
            }
        }

    ZooSpotBackground {

        ZooSpotScreen {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {

                Spacer(
                    modifier = Modifier.height(20.dp)
                )

                ZooSpotTitle(
                    title = "Preferences",
                    subtitle = null
                )

                Spacer(
                    modifier = Modifier.height(24.dp)
                )

                Text(
                    text = "Tracked Animals",
                    style =
                        MaterialTheme.typography.titleLarge,
                    color =
                        MaterialTheme.colorScheme.primary
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                LazyColumn(
                    modifier =
                        Modifier.heightIn(max = 220.dp),

                    verticalArrangement =
                        Arrangement.spacedBy(8.dp)
                ) {

                    items(
                        viewModel.user?.trackedAnimals
                            ?: emptyList()
                    ) { animal ->

                        Card(
                            modifier =
                                Modifier.fillMaxWidth(),

                            colors =
                                CardDefaults.cardColors(
                                    containerColor =
                                        MaterialTheme
                                            .colorScheme
                                            .surface
                                )
                        ) {

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),

                                horizontalArrangement =
                                    Arrangement.SpaceBetween
                            ) {

                                Text(
                                    text = animal,
                                    style =
                                        MaterialTheme
                                            .typography
                                            .bodyLarge
                                )

                                Text(
                                    text = "Remove",
                                    color =
                                        MaterialTheme
                                            .colorScheme
                                            .primary,

                                    modifier =
                                        Modifier
                                            .padding(end = 8.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                ZooSpotTextField(
                    value = newAnimal,
                    onValueChange = {
                        newAnimal = it
                    },
                    label = "Animal Name"
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                ZooSpotButton(
                    text = "Add Animal",
                    onClick = {

                        if (newAnimal.isNotBlank()) {

                            viewModel.addAnimal(
                                newAnimal.trim()
                            )

                            newAnimal = ""
                        }
                    }
                )

                Spacer(
                    modifier = Modifier.height(24.dp)
                )

                Text(
                    text = "Notification Radius",
                    style =
                        MaterialTheme.typography.titleLarge,
                    color =
                        MaterialTheme.colorScheme.primary
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                Text(
                    text =
                        "${viewModel.user?.notificationRadiusKm ?: 25} km",

                    style =
                        MaterialTheme.typography.titleMedium,

                    modifier = Modifier.align(alignment = Alignment.CenterHorizontally)
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                Row(
                    horizontalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {

                    ZooSpotButton(
                        text = "-",
                        modifier = Modifier.weight(1f),
                        onClick = {

                            val current =
                                viewModel.user
                                    ?.notificationRadiusKm
                                    ?: 25

                            if (current > 1) {

                                viewModel.saveNotificationRadius(
                                    current - 1
                                )
                            }
                        }
                    )

                    ZooSpotButton(
                        text = "+",
                        modifier = Modifier.weight(1f),
                        onClick = {

                            val current =
                                viewModel.user
                                    ?.notificationRadiusKm
                                    ?: 25

                            if (current < 100) {

                                viewModel.saveNotificationRadius(
                                    current + 1
                                )
                            }
                        }
                    )
                }

                Spacer(
                    modifier = Modifier.height(24.dp)
                )

                Text(
                    text = "Home Location",
                    style =
                        MaterialTheme.typography.titleLarge,
                    color =
                        MaterialTheme.colorScheme.primary
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                Text(
                    text =
                        "Latitude: ${viewModel.user?.homeLatitude ?: 0.0}"
                )

                Text(
                    text =
                        "Longitude: ${viewModel.user?.homeLongitude ?: 0.0}"
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                ZooSpotButton(
                    text = "Set Current Location",
                    onClick = {

                        locationPermissionLauncher.launch(
                            Manifest.permission.ACCESS_FINE_LOCATION
                        )
                    }
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                ZooSpotTextField(
                    value = locationName,
                    onValueChange = {
                        locationName = it
                    },
                    label = "City or Location"
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                ZooSpotButton(
                    text = "Save Location",
                    onClick = {

                        if (locationName.isBlank()) {
                            return@ZooSpotButton
                        }

                        val helper =
                            GeocodingHelper(context)

                        helper.getCoordinatesFromName(
                            locationName
                        ) { lat, lon ->

                            viewModel.saveHomeLocation(
                                lat,
                                lon
                            )
                        }
                    }
                )

                Spacer(
                    modifier = Modifier.height(24.dp)
                )

                ZooSpotButton(
                    text = "Back",
                    onClick = onBack
                )
            }
        }
    }
}