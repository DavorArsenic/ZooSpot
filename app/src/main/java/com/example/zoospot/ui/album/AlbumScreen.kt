package com.example.zoospot.ui.album

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.zoospot.ui.components.ZooSpotBackground
import com.example.zoospot.ui.components.ZooSpotButton
import com.example.zoospot.ui.components.ZooSpotTitle
import com.example.zoospot.utils.ImageUtils
import com.example.zoospot.viewmodel.AlbumViewModel
import com.google.firebase.auth.FirebaseAuth
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.Date

@Composable
fun AlbumScreen(
    onBack: () -> Unit,
    viewModel: AlbumViewModel = viewModel()
) {

    LaunchedEffect(Unit) {

        val userId =
            FirebaseAuth
                .getInstance()
                .currentUser
                ?.uid
                ?: return@LaunchedEffect

        viewModel.loadSightings(userId)
    }

    ZooSpotBackground {

        Column(
            modifier = Modifier.padding(24.dp)
        ) {

            Spacer(modifier = Modifier.height(20.dp))

            ZooSpotTitle(
                title = "My Wildlife Album",
                subtitle = null
            )

            Spacer(modifier = Modifier.height(20.dp))

            LazyColumn(
                verticalArrangement =
                    Arrangement.spacedBy(12.dp),

                modifier = Modifier.weight(1f)
            ) {

                items(viewModel.sightings) { sighting ->

                    val locale = remember {
                        Locale.getDefault()
                    }

                    val formattedDate = remember(sighting.timestamp) {
                        SimpleDateFormat(
                            "dd.MM.yyyy. HH:mm",
                            locale
                        ).format(
                            Date(sighting.timestamp)
                        )
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth(),

                        shape =
                            MaterialTheme.shapes.large,

                        colors =
                            CardDefaults.cardColors(
                                containerColor =
                                    MaterialTheme
                                        .colorScheme
                                        .surface
                            )
                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            if (
                                sighting.imageBase64
                                    .isNotBlank()
                            ) {

                                val bitmap =
                                    ImageUtils.base64ToBitmap(
                                        sighting.imageBase64
                                    )

                                Image(
                                    bitmap =
                                        bitmap.asImageBitmap(),

                                    contentDescription = null,

                                    modifier =
                                        Modifier.size(200.dp)
                                )

                                Spacer(
                                    modifier =
                                        Modifier.height(12.dp)
                                )
                            }

                            Text(
                                text =
                                    sighting.animalName,

                                style =
                                    MaterialTheme
                                        .typography
                                        .titleLarge,

                                color =
                                    MaterialTheme
                                        .colorScheme
                                        .primary
                            )

                            Spacer(
                                modifier =
                                    Modifier.height(8.dp)
                            )

                            Text(
                                text =
                                    sighting.notes,

                                style =
                                    MaterialTheme
                                        .typography
                                        .bodyMedium
                            )

                            Spacer(
                                modifier =
                                    Modifier.height(8.dp)
                            )

                            Text(
                                text = sighting.locationName,

                                style =
                                    MaterialTheme
                                        .typography
                                        .bodySmall

                            )

                            Text(
                                text = "Observed: $formattedDate",
                                style = MaterialTheme.typography.bodySmall
                            )

                            Spacer(
                                modifier =
                                    Modifier.height(8.dp)
                            )

                            ZooSpotButton(
                                text = "Delete",
                                onClick = {

                                    val userId =
                                        FirebaseAuth
                                            .getInstance()
                                            .currentUser
                                            ?.uid
                                            ?: return@ZooSpotButton

                                    viewModel.deleteSighting(
                                        sighting.id,
                                        userId
                                    )
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            ZooSpotButton(
                text = "Back",
                onClick = onBack
            )
        }
    }
}