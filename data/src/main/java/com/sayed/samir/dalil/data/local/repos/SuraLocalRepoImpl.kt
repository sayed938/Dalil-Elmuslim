package com.sayed.samir.dalil.data.local.repos

import com.sayed.samir.dalil.data.local.MoslimDatabase
import com.sayed.samir.dalil.data.local.mappers.toInsertEntity
import com.sayed.samir.dalil.data.local.mappers.toSuraLocal
import com.sayed.samir.dalil.domain.local.model.SuraLocalData
import com.sayed.samir.dalil.domain.local.repo.SuraLocalRepo
import javax.inject.Inject

class SuraLocalRepoImpl @Inject constructor(private val local: MoslimDatabase) : SuraLocalRepo {
    override suspend fun suraLocalSura(): List<SuraLocalData> =
        local.moshafData().getAllSurah().map { it.toSuraLocal(it) }

    override suspend fun insertLocalSura(sura: SuraLocalData) {
        local.moshafData().saveSura(sura.toInsertEntity(sura))
    }

    override suspend fun getCustomSura(sura: Int): List<SuraLocalData> =local.moshafData().getSurah(sura).map { it.toSuraLocal(it) }

    }