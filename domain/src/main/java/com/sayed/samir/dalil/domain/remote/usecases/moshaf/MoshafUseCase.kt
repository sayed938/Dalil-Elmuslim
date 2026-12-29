package com.sayed.samir.dalil.domain.remote.usecases.moshaf

import com.sayed.samir.dalil.domain.remote.models.SuraTextEntity
import com.sayed.samir.dalil.domain.remote.repos.SuraTextRepo
import javax.inject.Inject

class MoshafUseCase @Inject constructor(private val moshafRepo: SuraTextRepo) : MoshafUseCaseRepo {
    override suspend fun getSuraTextUseCase(suraNumber: Int): SuraTextEntity =
        moshafRepo.getSuraTxtRepo(suraNumber)
}