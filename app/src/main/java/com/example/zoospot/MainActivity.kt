package com.example.zoospot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.zoospot.ui.navigation.ZooSpotNavGraph
import com.example.zoospot.ui.theme.ZooSpotTheme
import androidx.work.*
import java.util.concurrent.TimeUnit
import android.Manifest
import android.os.Build
import androidx.core.app.ActivityCompat
import com.example.zoospot.workers.NotificationWorker
import androidx.work.OneTimeWorkRequestBuilder

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        val workRequest =

            PeriodicWorkRequestBuilder<NotificationWorker>(
                15,
                TimeUnit.MINUTES
            )
                .build()

        WorkManager
            .getInstance(this)
            .enqueueUniquePeriodicWork(
                "notification_worker",
                ExistingPeriodicWorkPolicy.UPDATE,
                workRequest
            )

        runNotificationCheckNow()

        if (Build.VERSION.SDK_INT >= 33) {

            ActivityCompat.requestPermissions(

                this,

                arrayOf(
                    Manifest.permission
                        .POST_NOTIFICATIONS
                ),

                1
            )
        }

        setContent {
            ZooSpotTheme {
                ZooSpotNavGraph()
            }
        }
    }
    private fun runNotificationCheckNow() {

        val workRequest =
            OneTimeWorkRequestBuilder<NotificationWorker>()
                .build()

        WorkManager
            .getInstance(this)
            .enqueue(workRequest)
    }
}

