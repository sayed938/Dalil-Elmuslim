package com.sayed.samir.dalil.domain.local.usecase.getMoshaf

import com.sayed.samir.dalil.domain.local.model.SuraLocalData
import com.sayed.samir.dalil.domain.local.repo.SuraLocalRepo
import javax.inject.Inject

class LocalSuraUseCase @Inject constructor(private val localSura: SuraLocalRepo):
    LocalSuraRepoUseCase {
    override suspend fun getLocalSuraUseCase(): List<SuraLocalData> =localSura.suraLocalSura()
}