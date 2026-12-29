package com.sayed.samir.dalil.data.local.moshaf

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "moshaf_table", primaryKeys = ["suraId"])

data class MoshafEntity(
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
    val juza:Int,
    val suraNumber: Int
)
