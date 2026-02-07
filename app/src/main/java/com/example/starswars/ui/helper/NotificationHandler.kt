package com.example.starswars.ui.helper

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.starswars.R
import kotlin.random.Random

class NotificationHandler(private val context: Context) {

    private val notificationManager =
        context.getSystemService(NotificationManager::class.java)

    private val notificationChannelID = "people_channel_id"

    init {
        createNotificationChannel()
    }

    /**
     * Se encarga de crear el canal para la publicación de notificaciones.
     */
    private fun createNotificationChannel() {
        // Creo el canal
        val channel = NotificationChannel(
            notificationChannelID,
            "Personajes",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Notificaciones de creación de personajes"
        }

        // Creo un canal de notificaciones para el canal creado anteriormente
        notificationManager.createNotificationChannel(channel)
    }

    /**
     * Encargado de lanzar la notificación
     */
    fun showSimpleNotification(contentTitle: String, contentText: String) {
        val notification = NotificationCompat.Builder(context, notificationChannelID)
            .setContentTitle(contentTitle)
            .setContentText(contentText)
            .setSmallIcon(R.drawable.darthvader_icono)
            .setPriority(NotificationCompat.PRIORITY_HIGH) //! IMPORTANTE
            .setAutoCancel(true) //! IMPORTANTE
            .build()

        notificationManager.notify(Random.nextInt(), notification)
    }

}