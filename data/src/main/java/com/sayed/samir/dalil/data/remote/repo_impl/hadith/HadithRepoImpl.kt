package com.sayed.samir.dalil.data.remote.repo_impl.hadith

import com.sayed.samir.dalil.data.remote.services.hadith.HadithService
import com.sayed.samir.dalil.data.utils.HadithApiKey
import com.sayed.samir.dalil.domain.remote.models.hadith.HadithBooksEntity
import com.sayed.samir.dalil.domain.remote.models.hadith.HadithDetailsEntity
import com.sayed.samir.dalil.domain.remote.repos.hadith.HadithBooksRepo
import com.sayed.samir.dalil.domain.remote.repos.hadith.HadithDetailsRepo
import javax.inject.Inject

class HadithRepoImpl @Inject constructor(private val hadithBookService: HadithService) :
    HadithBooksRepo {
    override suspend fun hadithBookRepo(slug: String): HadithBooksEntity =
        hadithBookService.getAllHadithBooks(slug, HadithApiKey)
}

class HadithDetailsRepoImpl @Inject constructor(private val hadithDetailsService: HadithService) :
    HadithDetailsRepo {
    override suspend fun getHadithDetails(
        booksSlug: String,
        chapterId: String,page: String
    ): HadithDetailsEntity =
        hadithDetailsService.getHadithDetailsService(HadithApiKey, booksSlug, chapterId,page)
}