package com.sayed.samir.dalil.domain.remote.repos.hadith

import com.sayed.samir.dalil.domain.remote.models.hadith.HadithDetailsEntity

interface HadithDetailsRepo {
    suspend fun getHadithDetails(booksSlug: String, chapterId: String,page: String): HadithDetailsEntity
}