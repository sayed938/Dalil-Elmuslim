package com.sayed.samir.dalil.feature_listening.viewmodel

import android.annotation.SuppressLint
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.media3.session.MediaController
import com.sayed.samir.dalil.feature.ListenState
import com.sayed.samir.dalil.feature.QuranPlayerManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class ListenViewModel @Inject constructor(
    private val playerManager: QuranPlayerManager,
    saveStateHandle: SavedStateHandle
) : ViewModel() {
    private var _playStatus = MutableStateFlow<ListenState>(ListenState.Start)
    val playStatus = playerManager.playStatus
    private var currentUrl: String? = null
    private var pendingUrl: String? = null
    private var controller: MediaController? = null

    val suraNum: MutableStateFlow<Int> =
        saveStateHandle.getMutableStateFlow(
            "suraNum",
            1
        )
    val playedSura = playerManager.suraNum
    val readerName: StateFlow<String> =
        saveStateHandle.getStateFlow(
            "readerName",
            ""
        )
    val readerPlayed = playerManager.readerPlayed
    val suraServer: StateFlow<String> = saveStateHandle.getStateFlow("server", "")
    fun skipNext(num: Int) {
        playerManager.next(playedSura.value)
    }

    fun skipPrevious(num: Int) {
        playerManager.previous(playedSura.value)
    }
    fun connectPlayer() {
        playerManager.connect()
    }


    private fun updateCurrentSura() {
        controller
            ?.currentMediaItem
            ?.mediaId
            ?.toIntOrNull()
            ?.let {
                suraNum.value = it
            }

    }

    fun playSurah(sura:Int,url: String) {
        playerManager.playSurah(sura,url,readerName.value)
    }

    fun pause() {
        playerManager.pause()
    }

    fun resume() {
        playerManager.play()
    }

    fun stop() {
        controller?.stop()

    }

    @SuppressLint("EmptySuperCall")
    override fun onCleared() {
        controller = null

        super.onCleared()
    }
}