package com.sayed.samir.dalil.data.local.moshaf

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface MoshafDao {
    @Upsert
    suspend fun saveSura(sura: MoshafEntity)
    @Query("SELECT * FROM moshaf_table WHERE suraNumber = :id ORDER BY pageNumber ASC ,ayahNumber ASC")
    suspend fun getSurah(id: Int):List<MoshafEntity>
    @Query("SELECT * FROM moshaf_table")
    suspend fun getAllSurah():List<MoshafEntity>
}