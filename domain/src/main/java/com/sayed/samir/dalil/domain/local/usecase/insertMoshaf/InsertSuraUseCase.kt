package com.sayed.samir.dalil.domain.local.usecase.insertMoshaf

import com.sayed.samir.dalil.domain.local.model.SuraLocalData
import com.sayed.samir.dalil.domain.local.repo.SuraLocalRepo
import javax.inject.Inject

class InsertSuraUseCase @Inject constructor(private val suraRepo: SuraLocalRepo) :
    InsertLocalSuraUseCaseRepo {
    override suspend fun insertSuraUseCase(sura: SuraLocalData) {
        suraRepo.insertLocalSura(sura)
    }
}