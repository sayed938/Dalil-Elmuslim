package com.sayed.samir.dalil.feature_listening.viewmodel

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sayed.samir.dalil.domain.remote.models.ReaderEntity
import com.sayed.samir.dalil.domain.remote.usecases.reader.ReaderUseCase
import com.sayed.samir.dalil.feature.QuranPlayerManager
import com.sayed.samir.dalil.feature_listening.viewmodel.state.ListenState
import com.sayed.samir.dalil.feature_listening.viewmodel.state.ReaderState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SuraViewModel @Inject constructor(
    private val reader: ReaderUseCase,
    private val playerManager: QuranPlayerManager
) : ViewModel() {
    private var _suraSearchQuery = mutableStateOf("")
    var suraSearchQuery: State<String> = _suraSearchQuery
    private var _readerSearchQuery = mutableStateOf("")
    var readerSearchQuery: State<String> = _readerSearchQuery
    private var _suraList: MutableState<List<String>> = mutableStateOf(emptyList())
    private var _readerState = MutableStateFlow<ReaderState>(ReaderState.Idle)
    val readerState: StateFlow<ReaderState> = _readerState.asStateFlow()
    private var _suraNum = MutableStateFlow(1)
    val suraNum = _suraNum.asStateFlow()
    private var _readerList: MutableState<List<ReaderEntity>> = mutableStateOf(emptyList())
    val readerPlayed = playerManager.readerPlayed
    val suraPlayed = playerManager.suraNum

    private var _playStatus = MutableStateFlow<ListenState>(ListenState.Start)
    val playStatus = playerManager.playStatus

    init {
        Log.d("sayed_view", "Init")
        getAllReaders()
        var ls = mutableListOf<String>()
        for (i in 1..114) {
            ls.add(com.sayed.samir.dalil.data.utils.suraList[i]!!)
        }
        _suraList.value = ls
        connectPlayer()
    }

    fun updateSuraQuerySearch(sura: String) {
        _suraSearchQuery.value = sura
        updateSuraList()
    }

    fun updateReaderQuerySearch(reader: String) {
        _readerSearchQuery.value = reader
    }

    fun insertReaders(reader: List<ReaderEntity>) {
        _readerList.value = reader
    }

    fun updateSuraList(): List<String> {
        return _suraList.value.filter { it.contains(suraSearchQuery.value) }
    }

    fun updateSuraNum(number: Int) {
        _suraNum.update { number }
    }

    fun updateReadersList(): List<ReaderEntity> {
        return _readerList.value.filter { it.name.contains(_readerSearchQuery.value) }.filter {
            it.moshaf.any { m ->
                m.surah_list.split(",").contains(suraNum.value.toString())
            }
        }
    }

    fun getAllReaders() {
        _readerState.value = ReaderState.Loading
        viewModelScope.launch(Dispatchers.IO) {
            try {
                _readerState.value = ReaderState.Success(reader.getAllReadersUseCase())
            } catch (e: Exception) {
                _readerState.value = ReaderState.OnFailure(e.message.toString())
            }

        }
    }

    fun connectPlayer() {
        playerManager.connect()
    }

    fun pause() {
        playerManager.pause()
    }

    fun resume() {
        playerManager.play()
    }

    fun skipPrevious() {
        Log.d("sayed_suranumber",suraPlayed.value.toString())
        playerManager.previous(suraPlayed.value)
    }
    fun skipNext(){
        Log.d("sayed_suranumber",suraPlayed.value.toString())
        playerManager.next(suraPlayed.value)
    }

    @SuppressLint("EmptySuperCall")
    override fun onCleared() {
        playerManager.clear()
        super.onCleared()
    }

}