package com.isaix.core.audio

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.media3.session.MediaSession
import androidx.media3.exoplayer.ExoPlayer

class MediaSessionManager(
    private val context: Context,
    private val player: ExoPlayer
) {
    private var mediaSession: MediaSession? = null

    fun initialize(activityIntent: Intent) {
        val pendingIntent = PendingIntent.getActivity(
            context, 0, activityIntent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        mediaSession = MediaSession.Builder(context, player)
            .setSessionActivity(pendingIntent)
            .build()
    }

    fun release() {
        mediaSession?.release()
        mediaSession = null
    }
}
