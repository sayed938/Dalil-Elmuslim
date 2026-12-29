package com.sayed.samir.dalil.domain.local.model

data class SuraLocalData(
    val suraId: Int,
    val ayah: String,
    val ayahNumber: Int,
    val pageNumber: Int,
    val sajda: Boolean,
    val hizbQuarter: Int,
    val suraName: String,
    val englishName: String,
    val revelationType: String,
    val numberOfAyahs: Int,
    val juza: Int,
    val suraNumber: Int
)
