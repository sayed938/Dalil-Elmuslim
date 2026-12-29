package com.sayed.samir.dalil.domain.remote.repos

import com.sayed.samir.dalil.domain.remote.models.ReaderEntity

interface ReaderRepo {
    suspend fun getAllReaders(): List<ReaderEntity>
}