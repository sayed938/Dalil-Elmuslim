package com.sayed.samir.dalil.domain.local.usecase.getMoshaf

import com.sayed.samir.dalil.domain.local.model.SuraLocalData

interface LocalSuraRepoUseCase {
    suspend fun getLocalSuraUseCase(): List<SuraLocalData>
}