package com.sayed.samir.dalil.data.remote.di

import com.sayed.samir.dalil.data.remote.repo_impl.MoshafRepoImpl
import com.sayed.samir.dalil.data.remote.services.MoshafService
import com.sayed.samir.dalil.domain.remote.repos.SuraTextRepo
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MoshafModule {
    @Singleton
    @Provides
    fun provideMoshafRepo(moshafService: MoshafService): SuraTextRepo =
        MoshafRepoImpl(moshafService)
}