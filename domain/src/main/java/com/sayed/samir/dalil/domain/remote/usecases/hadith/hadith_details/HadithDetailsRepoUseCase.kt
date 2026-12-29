package com.sayed.samir.dalil.domain.remote.usecases.hadith.hadith_details

import com.sayed.samir.dalil.domain.remote.models.hadith.HadithDetailsEntity

interface HadithDetailsRepoUseCase {
    suspend fun getHadithDetailsUseCase(
        booksSlugUseCase: String,
        chapterIdUseCase: String,
        pageUseCase: String
    ): HadithDetailsEntity
}