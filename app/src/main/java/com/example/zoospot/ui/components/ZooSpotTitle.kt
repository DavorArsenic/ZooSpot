package com.example.zoospot.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun ZooSpotTitle(
    title: String = "ZooSpot",
    subtitle: String? = "Wildlife Tracking App"
) {

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Text(
            text = title,
            style =
                MaterialTheme.typography.headlineLarge,
            color =
                MaterialTheme.colorScheme.primary
        )

        subtitle?.let {

            Text(
                text = it,
                style =
                    MaterialTheme.typography.bodyLarge
            )
        }
    }
}