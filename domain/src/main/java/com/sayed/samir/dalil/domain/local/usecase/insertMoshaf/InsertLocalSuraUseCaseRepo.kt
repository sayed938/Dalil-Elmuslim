package com.sayed.samir.dalil.domain.local.usecase.insertMoshaf

import com.sayed.samir.dalil.domain.local.model.SuraLocalData

interface InsertLocalSuraUseCaseRepo {
    suspend fun insertSuraUseCase(sura: SuraLocalData)
}