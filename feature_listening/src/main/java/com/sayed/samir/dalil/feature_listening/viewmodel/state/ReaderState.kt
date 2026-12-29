package com.sayed.samir.dalil.feature_listening.viewmodel.state

import com.sayed.samir.dalil.domain.remote.models.ReaderEntity

sealed class ReaderState {
    object Idle: ReaderState()
    object Loading: ReaderState()
    data class Success(val reader: List<ReaderEntity>): ReaderState()
    data class OnFailure(val error: String): ReaderState()
}