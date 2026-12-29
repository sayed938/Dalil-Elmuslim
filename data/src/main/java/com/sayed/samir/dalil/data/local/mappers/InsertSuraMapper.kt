package com.sayed.samir.dalil.data.local.mappers

import com.sayed.samir.dalil.data.local.moshaf.MoshafEntity
import com.sayed.samir.dalil.domain.local.model.SuraLocalData

fun SuraLocalData.toInsertEntity(sura: SuraLocalData): MoshafEntity {
    return sura.let {
        MoshafEntity(
            suraId,
            ayah,
            ayahNumber,
            pageNumber,
            sajda,
            hizbQuarter,
            suraName,
            englishName,
            revelationType,
            numberOfAyahs,
            juza,
            suraNumber
        )
    }
}