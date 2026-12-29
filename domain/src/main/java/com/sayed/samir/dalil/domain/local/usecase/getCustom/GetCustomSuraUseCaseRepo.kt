package com.sayed.samir.dalil.domain.local.usecase.getCustom

import com.sayed.samir.dalil.domain.local.model.SuraLocalData

interface GetCustomSuraUseCaseRepo {
     suspend fun getCustomSuraUseCase(suraNum:Int): List<SuraLocalData>
}