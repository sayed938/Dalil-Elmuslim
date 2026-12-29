package com.sayed.samir.dalil.domain.local.repo

import com.sayed.samir.dalil.domain.local.model.SuraLocalData

interface SuraLocalRepo {
    suspend fun suraLocalSura():List<SuraLocalData>
    suspend fun insertLocalSura(sura: SuraLocalData)
    suspend fun getCustomSura(sura: Int): List<SuraLocalData>
}