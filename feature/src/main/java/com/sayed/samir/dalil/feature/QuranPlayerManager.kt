package com.sayed.samir.dalil.feature

import android.content.ComponentName
import android.content.Context
import android.util.Log
import androidx.core.content.ContextCompat
import androidx.core.net.toUri
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import com.sayed.samir.dalil.data.utils.suraList
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class QuranPlayerManager(private val context: Context) {
    private val _isPlaying = MutableStateFlow(false)
    val isPlaying = _isPlaying.asStateFlow()
    private val _suraNumber = MutableStateFlow<Int?>(null)
    val suraNumber = _suraNumber.asStateFlow()
    private var controller: MediaController? = null
    private val _suraNum = MutableStateFlow(1)
    val suraNum = _suraNum.asStateFlow()
    var currentUrl = ""
    private var pendingUrl: String? = null

    private val _readerPlayed = MutableStateFlow("")
    val readerPlayed = _readerPlayed.asStateFlow()

    private val _playStatus = MutableStateFlow<ListenState>(ListenState.Start)
    val playStatus = _playStatus.asStateFlow()
    fun connect() {

        if (controller != null) {
            return
        }

        val token = SessionToken(
            context,
            ComponentName(
                context,
                QuranPlaybackService::class.java
            )
        )

        val future = MediaController.Builder(
            context,
            token
        ).buildAsync()

        future.addListener(
            {
                controller = future.get()

                setupListener(controller!!)
            },
            ContextCompat.getMainExecutor(context)
        )
    }

    private fun setupListener(controller: MediaController) {

        controller.addListener(object : Player.Listener {

            override fun onMediaItemTransition(
                mediaItem: MediaItem?,
                reason: Int
            ) {
                mediaItem?.mediaId
                    ?.toIntOrNull()
                    ?.let {
                        _suraNum.value = it
                    }
                currentUrl = controller.currentMediaItem?.localConfiguration?.uri.toString()
                _readerPlayed.value =
                    mediaItem?.mediaMetadata?.artist
                        ?.toString()
                        .orEmpty()
            }

            override fun onIsPlayingChanged(isPlaying: Boolean) {
                _playStatus.value =
                    if (!isPlaying) {
                        ListenState.Pause
                    } else {
                        ListenState.Resume
                    }
            }
        })
    }

    fun play() {
        controller?.play()
    }

    fun pause() {
        controller?.pause()
    }

    fun currentSura() {
        _suraNumber.update {
            controller?.currentMediaItem
                ?.mediaId
                ?.toIntOrNull()
        }
    }

    fun clear() {
        controller = null
    }

    fun next(num: Int) {
        _suraNum.value = num + 1
        currentUrl = "${currentUrl.dropLast(7)}${"%03d.mp3".format(_suraNum.value)}"
        pause()
        playSurah(_suraNum.value,currentUrl,readerPlayed.value)
    }

    fun previous(num: Int) {
        _suraNum.value = num - 1
        currentUrl = "${currentUrl.dropLast(7)}${"%03d.mp3".format(_suraNum.value)}"
        pause()
        playSurah(_suraNum.value,currentUrl,readerPlayed.value)
    }
    fun playSurah(suraNumber:Int,url: String,reader: String) {
        val mediaController = controller

        if (mediaController == null) {
            pendingUrl = url
            return
        }
        if (currentUrl == url && mediaController.isPlaying) {
            return
        }
        currentUrl = url
        val artworkUri =
            "android.resource://com.sayed.samir.dalil.moslm/${com.sayed.samir.dalil.core_ui.R.mipmap.dalil_muslim}".toUri()
        mediaController.setMediaItem(
            MediaItem.Builder().setMediaId(suraNumber.toString()).setUri(url).setMediaMetadata(
                MediaMetadata.Builder().setTitle(suraList[suraNumber])
                    .setArtist(reader).setArtworkUri(artworkUri).build()
            ).build()
        )
        mediaController.prepare()
        mediaController.play()

    }

}