package com.sayed.samir.dalil.data.remote.di

import com.sayed.samir.dalil.data.remote.repo_impl.ReaderRepoImpl
import com.sayed.samir.dalil.data.remote.services.ListeningService
import com.sayed.samir.dalil.domain.remote.repos.ReaderRepo
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ReaderModule {
@Singleton
@Provides
fun provideReaders(listen: ListeningService): ReaderRepo= ReaderRepoImpl(listen)
}