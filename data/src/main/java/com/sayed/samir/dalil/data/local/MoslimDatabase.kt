package com.sayed.samir.dalil.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.sayed.samir.dalil.data.local.moshaf.MoshafDao
import com.sayed.samir.dalil.data.local.moshaf.MoshafEntity

@Database(entities = [MoshafEntity::class], version = 1, exportSchema = false)
abstract class MoslimDatabase: RoomDatabase() {
    abstract fun moshafData(): MoshafDao
}