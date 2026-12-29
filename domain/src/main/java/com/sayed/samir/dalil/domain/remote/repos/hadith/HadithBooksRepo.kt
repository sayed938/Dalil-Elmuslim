package com.sayed.samir.dalil.domain.remote.repos.hadith

import com.sayed.samir.dalil.domain.remote.models.hadith.HadithBooksEntity

interface HadithBooksRepo {
    suspend fun hadithBookRepo(slug: String): HadithBooksEntity
}