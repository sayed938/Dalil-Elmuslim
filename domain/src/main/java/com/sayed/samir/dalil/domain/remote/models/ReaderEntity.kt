package com.sayed.samir.dalil.domain.remote.models

data class ReaderEntity(
    val id: Int,
    val name: String,
    val moshaf: List<Moshaf>
)

data class Moshaf(
    val id: Int,
    val name: String,
    val rewaya_id: Int,
    val server: String,
    val surah_total: Int,
    val moshaf_type: Int,
    val surah_list: String
)
