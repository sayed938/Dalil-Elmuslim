package com.sayed.samir.dalil.domain.remote.usecases.reader

import com.sayed.samir.dalil.domain.remote.models.ReaderEntity
import com.sayed.samir.dalil.domain.remote.repos.ReaderRepo
import javax.inject.Inject

class ReaderUseCase @Inject constructor(private val reader: ReaderRepo): ReaderUseCaseRepo {
    override suspend fun getAllReadersUseCase(): List<ReaderEntity> =reader.getAllReaders()
}