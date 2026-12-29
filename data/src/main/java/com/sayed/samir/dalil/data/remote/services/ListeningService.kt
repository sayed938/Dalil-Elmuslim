package com.sayed.samir.dalil.data.remote.services

import com.sayed.samir.dalil.data.remote.dto.ReaderDto
import com.sayed.samir.dalil.data.remote.dto.ReadersResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ListeningService {
    @GET("api/v3/reciters")
    suspend fun getReaders(@Query("language") language: String): ReadersResponse
}