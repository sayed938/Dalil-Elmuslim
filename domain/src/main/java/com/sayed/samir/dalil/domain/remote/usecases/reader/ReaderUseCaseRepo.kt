package com.sayed.samir.dalil.domain.remote.usecases.reader

import com.sayed.samir.dalil.domain.remote.models.ReaderEntity

interface ReaderUseCaseRepo {
    suspend fun getAllReadersUseCase(): List<ReaderEntity>
}