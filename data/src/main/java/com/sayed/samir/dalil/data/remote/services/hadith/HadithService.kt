package com.sayed.samir.dalil.data.remote.services.hadith

import com.sayed.samir.dalil.domain.remote.models.hadith.HadithBooksEntity
import com.sayed.samir.dalil.domain.remote.models.hadith.HadithDetailsEntity
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface HadithService {

    @GET("{book_type}/chapters")
    suspend fun getAllHadithBooks(
        @Path("book_type") bookType: String,
        @Query("apiKey") apiKey: String
    ): HadithBooksEntity

    @GET("hadiths/")
    suspend fun getHadithDetailsService(
        @Query("apiKey") apiKey: String,
        @Query("book") book: String,
        @Query("chapter") chapter: String,@Query("page") page: String
    ): HadithDetailsEntity
}