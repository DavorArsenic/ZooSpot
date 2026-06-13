package com.example.zoospot.ui.uploadphoto

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.zoospot.utils.TemporaryPhotoStorage

@Composable
fun UploadPhotoScreen(
    onPhotoSelected: () -> Unit,
    onBack: () -> Unit
) {

    val galleryLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetContent()
        ) { uri: Uri? ->

            if (uri != null) {

                TemporaryPhotoStorage.bitmap = null

                TemporaryPhotoStorage.imageUri = uri

                onPhotoSelected()
            } else {

                onBack()
            }
        }

    LaunchedEffect(Unit) {
        galleryLauncher.launch("image/*")
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}