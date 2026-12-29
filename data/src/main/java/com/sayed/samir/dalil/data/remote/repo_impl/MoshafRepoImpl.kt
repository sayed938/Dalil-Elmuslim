package com.sayed.samir.dalil.data.remote.repo_impl

import com.sayed.samir.dalil.data.remote.mappers.toMoshafEntity
import com.sayed.samir.dalil.data.remote.services.MoshafService
import com.sayed.samir.dalil.domain.remote.models.SuraTextEntity
import com.sayed.samir.dalil.domain.remote.repos.SuraTextRepo
import javax.inject.Inject

class MoshafRepoImpl @Inject constructor(private val moshaf: MoshafService) : SuraTextRepo {
    override suspend fun getSuraTxtRepo(suraNumber: Int): SuraTextEntity =
        moshaf.getSuraText(suraNumber).toMoshafEntity()
}