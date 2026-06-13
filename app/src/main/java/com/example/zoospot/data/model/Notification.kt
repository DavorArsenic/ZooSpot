package com.example.zoospot.data.model

data class Notification(

    val id: String = "",

    val userId: String = "",

    val title: String = "",

    val message: String = "",

    val timestamp: Long = System.currentTimeMillis(),

    val delivered: Boolean = false
)