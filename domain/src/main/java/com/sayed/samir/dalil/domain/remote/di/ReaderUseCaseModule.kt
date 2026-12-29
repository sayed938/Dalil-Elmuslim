package com.sayed.samir.dalil.domain.remote.di

import com.sayed.samir.dalil.domain.remote.repos.ReaderRepo
import com.sayed.samir.dalil.domain.remote.usecases.reader.ReaderUseCase
import com.sayed.samir.dalil.domain.remote.usecases.reader.ReaderUseCaseRepo
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ReaderUseCaseModule {

    @Singleton
    @Provides
    fun provideReaderUseCase(reader: ReaderRepo): ReaderUseCaseRepo {
        return ReaderUseCase(reader)
    }
}