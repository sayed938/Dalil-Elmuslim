package com.sayed.samir.dalil.core.shared

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.sayed.samir.dalil.domain.remote.models.ReaderEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class ListeningSharedViewModel @Inject constructor() : ViewModel() {
    private val _reader = MutableStateFlow<ReaderEntity?>(null)
    val reader = _reader.asStateFlow()
    private val _sura = MutableStateFlow("")
    val sura = _sura.asStateFlow()
    fun setReader(reader: ReaderEntity) {
        _reader.value = reader
    }
    fun setSura(sura: String) {
        _sura.value = sura
    }

}