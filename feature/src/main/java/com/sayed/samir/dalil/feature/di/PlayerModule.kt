package com.sayed.samir.dalil.feature.di

import android.content.Context
import com.sayed.samir.dalil.feature.QuranPlaybackService
import com.sayed.samir.dalil.feature.QuranPlayerManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object PlayerModule {
    @Singleton
    @Provides
    fun providePlayer( @ApplicationContext context: Context): QuranPlayerManager = QuranPlayerManager(context)

}