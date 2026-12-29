package com.sayed.samir.dalil.domain.remote.usecases.moshaf

import com.sayed.samir.dalil.domain.remote.models.SuraTextEntity

interface MoshafUseCaseRepo {
    suspend fun getSuraTextUseCase(suraNumber: Int): SuraTextEntity
}