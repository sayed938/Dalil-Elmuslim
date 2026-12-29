package com.sayed.samir.dalil.data.remote.dto

import com.sayed.samir.dalil.domain.remote.models.Ayahs

data class MoshafDto(val code: Int, val status: String, val data: SuraData)
data class SuraData(
    val number: Int,
    val name: String,
    val englishName: String,
    val englishNameTranslation: String,
    val revelationType: String,
    val numberOfAyahs: Int,
    val ayahs: List<Ayahs>,
    val edition: Edition
)



data class Edition(
    val identifier: String,
    val language: String,
    val name: String,
    val englishName: String,
    val format: String,
    val type: String,
    val direction: String
)