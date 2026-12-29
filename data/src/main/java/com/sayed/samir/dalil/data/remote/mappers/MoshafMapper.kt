package com.sayed.samir.dalil.data.remote.mappers

import com.sayed.samir.dalil.data.remote.dto.MoshafDto
import com.sayed.samir.dalil.domain.remote.models.SuraTextEntity

fun MoshafDto.toMoshafEntity(): SuraTextEntity {

    return SuraTextEntity(
        this.data.number,
        this.data.name,
        this.data.englishName,
        this.data.revelationType,
        this.data.numberOfAyahs,
        this.data.ayahs
    )
}