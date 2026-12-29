package com.sayed.samir.dalil.domain.remote.usecases.hadith

import com.sayed.samir.dalil.domain.remote.models.hadith.HadithBooksEntity

interface HadithBooksRepoUseCase {
    suspend fun getHadithBooksRepoUseCase(slug: String): HadithBooksEntity
}