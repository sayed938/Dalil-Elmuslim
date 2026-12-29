package com.sayed.samir.dalil.domain.remote.usecases.hadith

import com.sayed.samir.dalil.domain.remote.models.hadith.HadithBooksEntity
import com.sayed.samir.dalil.domain.remote.repos.hadith.HadithBooksRepo
import javax.inject.Inject

class HadithBooksUseCase @Inject constructor(private val hadithBookRepo: HadithBooksRepo) :
    HadithBooksRepoUseCase {
    override suspend fun getHadithBooksRepoUseCase(slug: String): HadithBooksEntity =
        hadithBookRepo.hadithBookRepo(slug)
}