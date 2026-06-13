package com.example.zoospot.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zoospot.data.model.Notification
import com.example.zoospot.data.repository.NotificationRepository
import kotlinx.coroutines.launch

class NotificationViewModel : ViewModel() {

    private val repository =
        NotificationRepository()

    var notifications by mutableStateOf<List<Notification>>(
        emptyList()
    )
        private set

    fun loadNotifications(
        userId: String
    ) {

        viewModelScope.launch {

            notifications =
                repository.getNotifications(
                    userId
                )
        }
    }
}