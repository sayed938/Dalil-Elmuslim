package com.sayed.samir.dalil.data.remote.mappers

import com.sayed.samir.dalil.data.remote.dto.ReaderDto
import com.sayed.samir.dalil.domain.remote.models.ReaderEntity

fun ReaderDto.toReaderEntity(): ReaderEntity {
    return ReaderEntity(id, name, moshaf)
}