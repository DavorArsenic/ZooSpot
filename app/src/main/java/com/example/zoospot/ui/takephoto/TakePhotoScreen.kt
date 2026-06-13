package com.example.zoospot.ui.takephoto

import android.graphics.Bitmap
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
fun TakePhotoScreen(
    onPhotoCaptured: () -> Unit,
    onBack: () -> Unit
) {

    val cameraLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.TakePicturePreview()
        ) { bitmap: Bitmap? ->

            if (bitmap != null) {

                TemporaryPhotoStorage.imageUri = null

                TemporaryPhotoStorage.bitmap = bitmap

                onPhotoCaptured()
            } else {

                onBack()
            }
        }

    LaunchedEffect(Unit) {
        cameraLauncher.launch(null)
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        CircularProgressIndicator()
    }
}