package com.sayed.samir.dalil.data.local.mappers

import com.sayed.samir.dalil.data.local.moshaf.MoshafEntity
import com.sayed.samir.dalil.domain.local.model.SuraLocalData

fun MoshafEntity.toSuraLocal(moshaf: MoshafEntity): SuraLocalData {
    return SuraLocalData(
        moshaf.suraId,
        moshaf.ayah,
        moshaf.ayahNumber,
        moshaf.pageNumber,
        moshaf.sajda,
        moshaf.hizbQuarter,
        moshaf.suraName,
        moshaf.englishName,
        moshaf.revelationType,
        moshaf.numberOfAyahs,
        moshaf.juza,
        moshaf.suraNumber
    )

}