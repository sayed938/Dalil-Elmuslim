package com.sayed.samir.dalil.feature_moshaf.viewmodel.states

import com.sayed.samir.dalil.domain.local.model.SuraLocalData

sealed class SuraState {
    object Idle: SuraState()
    data class  Loading(val loadData: String): SuraState()
    data class Success(val suraData: List<SuraLocalData>): SuraState()
    data class Failure(val suraError: String): SuraState()
}