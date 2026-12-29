package com.sayed.samir.dalil.domain.remote.repos

import com.sayed.samir.dalil.domain.remote.models.SuraTextEntity

interface SuraTextRepo {
    suspend fun getSuraTxtRepo(suraNumber: Int): SuraTextEntity
}