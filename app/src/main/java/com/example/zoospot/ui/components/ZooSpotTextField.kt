package com.example.zoospot.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.VisualTransformation

@Composable
fun ZooSpotTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    visualTransformation: VisualTransformation =
        VisualTransformation.None,
    trailingIcon: @Composable (() -> Unit)? = null
) {

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = {
            Text(label)
        },
        visualTransformation =
            visualTransformation,
        trailingIcon =
            trailingIcon,
        modifier = Modifier
            .fillMaxWidth()
    )
}