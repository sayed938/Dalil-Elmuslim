package com.sayed.samir.dalil.domain.remote.models

import com.google.gson.JsonElement
import kotlinx.serialization.Serializable



data class SuraTextEntity(
    val number: Int,
    val name: String,
    val englishName: String,
    val revelationType: String,
    val numberOfAyahs: Int,
    val ayahs: List<Ayahs>
)
data class Ayahs(
    val number: Int,
    val text: String,
    val numberInSurah: Int,
    val juz: Int,
    val manzil: Int,
    val page: Int,
    val ruku: Int,
    val hizbQuarter: Int,
    val sajda: JsonElement
)
data class Sajda(
    val id: Int,
    val recommended: Boolean,
    val obligatory: Boolean
)
