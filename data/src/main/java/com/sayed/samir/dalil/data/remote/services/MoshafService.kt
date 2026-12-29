package com.sayed.samir.dalil.data.remote.services

import com.sayed.samir.dalil.data.remote.dto.MoshafDto
import retrofit2.http.GET
import retrofit2.http.Path

interface MoshafService {
    @GET("v1/surah/{suraNumber}")
    suspend fun getSuraText(@Path("suraNumber") suraNumber: Int): MoshafDto
}