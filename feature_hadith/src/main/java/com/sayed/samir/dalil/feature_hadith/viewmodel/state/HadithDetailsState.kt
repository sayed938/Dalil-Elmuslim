package com.sayed.samir.dalil.feature_hadith.viewmodel.state

import com.sayed.samir.dalil.domain.remote.models.hadith.HadithDetailsEntity


sealed class HadithDetailsState {
    object Loading: HadithDetailsState()
    data class Success(val details: HadithDetailsEntity): HadithDetailsState()
    data class Failed(val error: String): HadithDetailsState()
}