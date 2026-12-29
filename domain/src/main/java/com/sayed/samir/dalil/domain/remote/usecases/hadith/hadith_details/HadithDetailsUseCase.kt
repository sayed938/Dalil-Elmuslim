package com.sayed.samir.dalil.domain.remote.usecases.hadith.hadith_details

import com.sayed.samir.dalil.domain.remote.models.hadith.HadithDetailsEntity
import com.sayed.samir.dalil.domain.remote.repos.hadith.HadithDetailsRepo
import javax.inject.Inject

class HadithDetailsUseCase @Inject constructor(private val hadithDetailsRepo: HadithDetailsRepo) :
    HadithDetailsRepoUseCase {
    override suspend fun getHadithDetailsUseCase(
        booksSlugUseCase: String,
        chapterIdUseCase: String,
        pageUseCase: String
    ): HadithDetailsEntity = hadithDetailsRepo.getHadithDetails(booksSlugUseCase, chapterIdUseCase,pageUseCase)
}