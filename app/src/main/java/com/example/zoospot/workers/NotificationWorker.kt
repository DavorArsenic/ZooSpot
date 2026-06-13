package com.example.zoospot.workers

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.zoospot.R
import com.example.zoospot.data.repository.NotificationRepository
import com.google.firebase.auth.FirebaseAuth
import android.os.Build
import android.util.Log

class NotificationWorker(

    context: Context,

    params: WorkerParameters

) : CoroutineWorker(
    context,
    params
) {

    private val repository =
        NotificationRepository()

    override suspend fun doWork(): Result {

        Log.d(
            "ZooSpotWorker",
            "Worker started"
        )

        val uid =
            FirebaseAuth.getInstance()
                .currentUser?.uid
                ?: return Result.success()

        Log.d(
            "ZooSpotWorker",
            "Current uid = $uid"
        )

        val notifications =
            repository.getUndeliveredNotifications(
                uid
            )

        Log.d(
            "ZooSpotWorker",
            "Found ${notifications.size} notifications"
        )

        notifications.forEach { notification ->

            Log.d(
                "ZooSpotWorker",
                "Sending notification ${notification.id}"
            )

            showNotification(
                notification.title,
                notification.message
            )

            repository.markDelivered(
                notification.id
            )

            Log.d(
                "ZooSpotWorker",
                "Marked delivered"
            )
        }

        return Result.success()
    }

    private fun showNotification(
        title: String,
        message: String
    ) {

        val channelId =
            "wildlife_alerts"

        val manager =
            applicationContext.getSystemService(
                Context.NOTIFICATION_SERVICE
            ) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            val channel =
                NotificationChannel(
                    channelId,
                    "Wildlife Alerts",
                    NotificationManager.IMPORTANCE_DEFAULT
                )

            manager.createNotificationChannel(
                channel
            )
        }

        val notification =
            NotificationCompat.Builder(
                applicationContext,
                channelId
            )
                .setSmallIcon(
                    R.drawable.ic_launcher_foreground
                )
                .setContentTitle(
                    title
                )
                .setContentText(
                    message
                )
                .setAutoCancel(true)
                .build()

        manager.notify(
            System.currentTimeMillis()
                .toInt(),
            notification
        )
    }
}