package com.sayed.samir.dalil.data.remote.dto

import com.sayed.samir.dalil.domain.remote.models.Moshaf
data class ReadersResponse(
    val reciters: List<ReaderDto>
)
data class ReaderDto( val id: Int,
                      val name: String,
                      val letter: String,
                      val date: String,
                      val moshaf: List<Moshaf>)

