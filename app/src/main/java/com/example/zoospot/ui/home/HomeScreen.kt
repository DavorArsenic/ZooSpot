package com.example.zoospot.ui.home

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.zoospot.ui.components.ZooSpotBackground
import com.example.zoospot.ui.components.ZooSpotButton
import com.example.zoospot.ui.components.ZooSpotScreen
import com.example.zoospot.ui.components.ZooSpotTitle


@Composable
fun HomeScreen(
    onTakePhoto: () -> Unit,
    onUploadPhoto: () -> Unit,
    onMap: () -> Unit,
    onAlbum: () -> Unit,
    onPreferences: () -> Unit,
    onLogout: () -> Unit
) {

    ZooSpotBackground {

        ZooSpotScreen {

            Spacer(
                modifier = Modifier.height(80.dp)
            )

            ZooSpotTitle(
                title = "Spot!",
                subtitle = null
            )

            Spacer(
                modifier = Modifier.height(24.dp)
            )

            ZooSpotButton(
                text = "Take a Picture",
                onClick = onTakePhoto
            )

            ZooSpotButton(
                text = "Upload from Gallery",
                onClick = onUploadPhoto
            )

            ZooSpotButton(
                text = "Check Local Area",
                onClick = onMap
            )

            ZooSpotButton(
                text = "My Album",
                onClick = onAlbum
            )

            ZooSpotButton(
                text = "Preferences",
                onClick = onPreferences
            )

            Spacer(modifier = Modifier.padding(50.dp))

            ZooSpotButton(
                text = "Logout",
                onClick = onLogout
            )
        }
    }
}