package com.example.zoospot.ui.sighting

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.zoospot.utils.LocationHelper
import com.example.zoospot.viewmodel.AddSightingViewModel
import com.google.firebase.auth.FirebaseAuth
import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.size
import androidx.compose.ui.graphics.asImageBitmap
import com.example.zoospot.utils.TemporaryPhotoStorage
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import com.example.zoospot.utils.ImageUtils
import com.example.zoospot.viewmodel.SpeciesViewModel
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.example.zoospot.workers.NotificationWorker
import com.example.zoospot.utils.GeocodingHelper
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import com.example.zoospot.ui.components.ZooSpotBackground
import com.example.zoospot.ui.components.ZooSpotButton
import com.example.zoospot.ui.components.ZooSpotCard
import com.example.zoospot.ui.components.ZooSpotScreen
import com.example.zoospot.ui.components.ZooSpotTextField
import com.example.zoospot.ui.components.ZooSpotTitle
import com.example.zoospot.ui.theme.DarkGreen

@Composable
fun AddSightingScreen(
    onBack: () -> Unit,
    onSightingSaved: () -> Unit,
    viewModel: AddSightingViewModel = viewModel()
) {

            val speciesViewModel: SpeciesViewModel = viewModel()
            val imageUri = TemporaryPhotoStorage.imageUri
            val imageBitmap = TemporaryPhotoStorage.bitmap
            val context = LocalContext.current
            var animalName by remember { mutableStateOf("") }
            var notes by remember { mutableStateOf("") }
            var latitude by remember { mutableStateOf(0.0) }
            var longitude by remember { mutableStateOf(0.0) }
            var locationName by remember { mutableStateOf("") }
            var errorMessage by remember { mutableStateOf<String?>(null) }
            val locationPermissionLauncher =
                rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.RequestPermission()
                ) { isGranted ->

                    if (isGranted) {

                        val helper = LocationHelper(context)

                        helper.getCurrentLocation { lat, lon ->

                            latitude = lat
                            longitude = lon
                        }
                    }
                }

            LaunchedEffect(viewModel.saveSuccess) {

                if (viewModel.saveSuccess) {

                    TemporaryPhotoStorage.bitmap = null
                    TemporaryPhotoStorage.imageUri = null

                    val workRequest =

                        OneTimeWorkRequestBuilder<
                                NotificationWorker
                                >().build()

                    WorkManager
                        .getInstance(context)
                        .enqueue(workRequest)

                    onSightingSaved()

                }
            }

    ZooSpotBackground {
        ZooSpotScreen() {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Spacer(modifier = Modifier.height(20.dp))

                ZooSpotTitle(
                    title = "Add Wildlife Sighting",
                    subtitle = null
                )

                Spacer(modifier = Modifier.height(16.dp))

                imageBitmap?.let {

                    Image(
                        bitmap = it.asImageBitmap(),
                        contentDescription = null,
                        modifier = Modifier.size(280.dp)
                            .align(Alignment.CenterHorizontally)
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                }

                imageUri?.let {

                    AsyncImage(
                        model = it,
                        contentDescription = null,
                        modifier = Modifier.size(280.dp)
                            .align(Alignment.CenterHorizontally)
                            .border(
                                width = 2.dp,
                                color = DarkGreen
                            ),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                }

                Spacer(modifier = Modifier.height(16.dp))

                ZooSpotTextField(
                    value = animalName,
                    onValueChange = { animalName = it },
                    label = "Animal Name"
                )

                Spacer(modifier = Modifier.height(12.dp))

                ZooSpotButton(
                    text = "Fetch Species Info",
                    onClick = {
                        speciesViewModel.fetchSpeciesInfo(
                            animalName
                        )
                    }
                )

                if (speciesViewModel.loading) {

                    Text(
                        text = "Loading species data...",
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                speciesViewModel.speciesInfo?.let { species ->

                    ZooSpotCard {

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text =
                                    "Scientific Name: ${species.scientificName}"
                            )

                            Text(
                                text =
                                    "Family: ${species.family}"
                            )

                            Text(
                                text =
                                    "Genus: ${species.genus}"
                            )

                            Text(
                                text =
                                    "Kingdom: ${species.kingdom}"
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                ZooSpotTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = "Notes"
                )

                Spacer(modifier = Modifier.height(12.dp))

                ZooSpotButton(
                    text = "Get Current Location",
                    onClick = {

                        locationPermissionLauncher.launch(
                            Manifest.permission.ACCESS_FINE_LOCATION
                        )
                    }
                )

                Spacer(modifier = Modifier.height(12.dp))

                ZooSpotTextField(
                    value = locationName,
                    onValueChange = {
                        locationName = it
                    },
                    label = "City or Location"
                )

                Spacer(modifier = Modifier.height(8.dp))

                ZooSpotButton(
                    text = "Use Location",
                    onClick = {

                        if (locationName.isBlank()) {
                            return@ZooSpotButton
                        }

                        val helper =
                            GeocodingHelper(context)

                        helper.getCoordinatesFromName(
                            locationName
                        ) { lat, lon ->

                            latitude = lat
                            longitude = lon
                        }
                    }
                )

                Spacer(modifier = Modifier.height(12.dp))

                ZooSpotCard {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = "Latitude: $latitude"
                        )

                        Text(
                            text = "Longitude: $longitude"
                        )

                        if (locationName.isNotBlank()) {

                            Text(
                                text =
                                    "Location: $locationName"
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                errorMessage?.let {

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = it,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                ZooSpotButton(
                    text = "Save Sighting",
                    onClick = {

                        val hasLocation =
                            locationName.isNotBlank() ||
                                    (latitude != 0.0 && longitude != 0.0)

                        when {

                            animalName.isBlank() -> {

                                errorMessage =
                                    "Please enter an animal name."

                                return@ZooSpotButton
                            }

                            !hasLocation -> {

                                errorMessage =
                                    "Please select or enter a location."

                                return@ZooSpotButton
                            }
                        }

                        errorMessage = null

                        val userId =
                            FirebaseAuth.getInstance()
                                .currentUser?.uid ?: ""

                        val imageBase64 =
                            when {

                                imageBitmap != null ->
                                    ImageUtils.bitmapToBase64(
                                        imageBitmap
                                    )

                                imageUri != null ->
                                    ImageUtils.uriToBase64(
                                        context,
                                        imageUri
                                    )

                                else -> ""
                            }

                        viewModel.saveSighting(
                            animalName = animalName,
                            notes = notes,
                            latitude = latitude,
                            longitude = longitude,
                            imageBase64 = imageBase64,
                            userId = userId,
                            locationName = locationName
                        )
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))

                if (viewModel.saveSuccess) {
                    ZooSpotCard {

                        Text(
                            text =
                                "Sighting saved successfully!",
                            modifier = Modifier.padding(16.dp),
                            color =
                                MaterialTheme.colorScheme.primary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                ZooSpotButton(
                    text = "Back",
                    onClick = {

                        TemporaryPhotoStorage.bitmap = null
                        TemporaryPhotoStorage.imageUri = null

                        onBack()
                    }
                )
            }
        }
    }
}