package com.sayed.samir.dalil.domain.local.usecase.getCustom

import com.sayed.samir.dalil.domain.local.model.SuraLocalData
import com.sayed.samir.dalil.domain.local.repo.SuraLocalRepo
import javax.inject.Inject

class GetCustomSuraUseCase @Inject constructor(private val sura: SuraLocalRepo) :
    GetCustomSuraUseCaseRepo {
    override suspend fun getCustomSuraUseCase(suraNum: Int): List<SuraLocalData> =
        sura.getCustomSura(suraNum)
}