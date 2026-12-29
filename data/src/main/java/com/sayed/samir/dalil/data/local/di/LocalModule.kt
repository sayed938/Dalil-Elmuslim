package com.sayed.samir.dalil.data.local.di

import android.content.Context
import androidx.room.Room
import com.sayed.samir.dalil.data.local.MoslimDatabase
import com.sayed.samir.dalil.data.local.moshaf.MoshafDao
import com.sayed.samir.dalil.data.local.repos.SuraLocalRepoImpl
import com.sayed.samir.dalil.domain.local.repo.SuraLocalRepo
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LocalModule {
    @Singleton
    @Provides
    fun provideMoshafDatabase(@ApplicationContext context: Context): MoslimDatabase {
        return Room.databaseBuilder(context, MoslimDatabase::class.java, "moslim_database").build()
    }
    @Provides
    fun provideMoshafDao(
        database: MoslimDatabase
    ): MoshafDao {
        return database.moshafData()
    }

    @Singleton
    @Provides
    fun provideLocalData(local: MoslimDatabase): SuraLocalRepo{
        return SuraLocalRepoImpl(local)
    }
}