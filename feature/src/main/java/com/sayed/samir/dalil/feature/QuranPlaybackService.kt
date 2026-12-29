package com.sayed.samir.dalil.feature

import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.session.MediaSession
import androidx.media3.session.MediaSessionService
import com.sayed.samir.dalil.data.utils.suraList
import javax.inject.Inject
import androidx.core.net.toUri

class QuranPlaybackService @Inject constructor() : MediaSessionService() {
    private lateinit var player: ExoPlayer
    private lateinit var mediaSession: MediaSession
    override fun onCreate() {
        super.onCreate()

        player = ExoPlayer.Builder(this)
            .build()
        player.addListener(object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                super.onPlaybackStateChanged(playbackState)

                if (playbackState == Player.STATE_ENDED) {
                    Log.d(
                        "QURAN_PLAYER",
                        "SURA ENDED"
                    )

                    val currentSura = player.currentMediaItem
                        ?.mediaId
                        ?.toIntOrNull()
                    Log.d(
                        "QURAN_PLAYER",
                        "sura: "+currentSura
                    )

                    val reader = player.currentMediaItem?.mediaMetadata?.artist.toString()
                    var title = suraList[currentSura]

                    val link = player.currentMediaItem?.localConfiguration?.uri
                    if (currentSura != null && currentSura < 114) {

                        val nextSura = currentSura + 1
                        title = suraList[nextSura]
                        val nextFile = "%03d.mp3".format(nextSura)

                        val nextUrl =
                            "${link.toString().dropLast(7)}$nextFile"
                        val artworkUri =
                            "android.resource://com.sayed.samir.dalil.moslm/${com.sayed.samir.dalil.core_ui.R.mipmap.dalil_muslim}".toUri()
                        player.setMediaItem(
                            MediaItem.Builder()
                                .setMediaId(nextSura.toString())
                                .setUri(nextUrl).setMediaMetadata(
                                    MediaMetadata.Builder().setTitle(title.toString())
                                        .setArtist(reader).setArtworkUri(artworkUri).build()
                                )
                                .build()
                        )

                        player.prepare()
                        player.play()
                    }
                }
            }

        })
        mediaSession = MediaSession.Builder(
            this,
            player
        ).build()
    }

    override fun onGetSession(controllerInfo: MediaSession.ControllerInfo): MediaSession {
        return mediaSession

    }

    override fun onTaskRemoved(rootIntent: Intent?) {
        Log.d("sayed_service", "Task removed")

        stopSelf()

        super.onTaskRemoved(rootIntent)
    }

    override fun onDestroy() {
        Log.d("sayed_service", "Service DESTROY")

        player.stop()
        mediaSession.release()
        player.release()

        super.onDestroy()

        Log.d("sayed_service", "Service REALLY DESTROYED")
    }

}