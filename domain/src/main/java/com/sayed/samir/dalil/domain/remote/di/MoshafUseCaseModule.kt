package com.sayed.samir.dalil.domain.remote.di

import com.sayed.samir.dalil.domain.remote.repos.SuraTextRepo
import com.sayed.samir.dalil.domain.remote.usecases.moshaf.MoshafUseCase
import com.sayed.samir.dalil.domain.remote.usecases.moshaf.MoshafUseCaseRepo
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MoshafUseCaseModule {
    @Singleton
    @Provides
    fun provideMoshafUseCase(moshafRepo: SuraTextRepo): MoshafUseCaseRepo =
        MoshafUseCase(moshafRepo)
}