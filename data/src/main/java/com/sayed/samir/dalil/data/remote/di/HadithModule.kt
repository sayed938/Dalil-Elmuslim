package com.sayed.samir.dalil.data.remote.di

import com.sayed.samir.dalil.data.remote.repo_impl.hadith.HadithDetailsRepoImpl
import com.sayed.samir.dalil.data.remote.repo_impl.hadith.HadithRepoImpl
import com.sayed.samir.dalil.data.remote.services.hadith.HadithService
import com.sayed.samir.dalil.domain.remote.repos.hadith.HadithBooksRepo
import com.sayed.samir.dalil.domain.remote.repos.hadith.HadithDetailsRepo
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object HadithModule {
    @Singleton
    @Provides
    fun provideHadithBooksRepo(hadithService: HadithService): HadithBooksRepo =
        HadithRepoImpl(hadithService)

    @Singleton
    @Provides
    fun provideHadithDetailsRepo(hadithService: HadithService): HadithDetailsRepo =
        HadithDetailsRepoImpl(hadithService)
}