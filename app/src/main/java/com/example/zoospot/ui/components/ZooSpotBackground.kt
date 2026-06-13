package com.example.zoospot.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.zoospot.R
import com.example.zoospot.ui.theme.LightGreen

@Composable
fun ZooSpotBackground(
    content: @Composable () -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(LightGreen)
    )
    {
        Image(
            painter = painterResource(R.drawable.logo1),
            contentDescription = null,
            modifier = Modifier
                .size(400.dp)
                .alpha(0.4f)
                .align(Alignment.Center)
        )

        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            content()
        }
    }
}