package com.sayed.samir.dalil.data.remote.repo_impl

import com.sayed.samir.dalil.data.remote.mappers.toReaderEntity
import com.sayed.samir.dalil.data.remote.services.ListeningService
import com.sayed.samir.dalil.domain.remote.models.ReaderEntity
import com.sayed.samir.dalil.domain.remote.repos.ReaderRepo
import javax.inject.Inject

class ReaderRepoImpl @Inject constructor(private val reader: ListeningService) : ReaderRepo {
    override suspend fun getAllReaders(): List<ReaderEntity> =
        reader.getReaders("ar").reciters.map { it.toReaderEntity() }
}