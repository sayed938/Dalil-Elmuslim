package com.sayed.samir.dalil.data.remote.di

import com.sayed.samir.dalil.data.remote.services.ListeningService
import com.sayed.samir.dalil.data.remote.services.MoshafService
import com.sayed.samir.dalil.data.remote.services.hadith.HadithService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Singleton
    @Provides
    @Named("Mp3Quran")
    fun provideMp3Retrofit(): Retrofit =
        Retrofit.Builder().baseUrl("https://www.mp3quran.net/").addConverterFactory(
            GsonConverterFactory.create()
        ).build()

    @Singleton
    @Provides
    @Named("Moshaf")
    fun provideMoshafRetrofit(): Retrofit =
        Retrofit.Builder().baseUrl("https://api.alquran.cloud/").addConverterFactory(
            GsonConverterFactory.create()
        ).build()

    @Singleton
    @Provides
    @Named("Hadith")
    fun provideHadithRetrofit(): Retrofit =
        Retrofit.Builder().baseUrl("https://hadithapi.com/api/").addConverterFactory(
            GsonConverterFactory.create()
        ).build()

    @Singleton
    @Provides
    fun provideListeningService(@Named("Mp3Quran") retrofit: Retrofit): ListeningService =
        retrofit.create(ListeningService::class.java)

    @Singleton
    @Provides
    fun provideMoshafService(@Named("Moshaf") retrofit: Retrofit): MoshafService = retrofit.create(
        MoshafService::class.java
    )

    @Singleton
    @Provides
    fun provideHadithBooksService(@Named("Hadith") retrofit: Retrofit): HadithService =
        retrofit.create(
            HadithService::class.java
        )
}