package com.sayed.samir.dalil.domain.remote.di

import com.sayed.samir.dalil.domain.remote.repos.hadith.HadithBooksRepo
import com.sayed.samir.dalil.domain.remote.repos.hadith.HadithDetailsRepo
import com.sayed.samir.dalil.domain.remote.usecases.hadith.HadithBooksRepoUseCase
import com.sayed.samir.dalil.domain.remote.usecases.hadith.HadithBooksUseCase
import com.sayed.samir.dalil.domain.remote.usecases.hadith.hadith_details.HadithDetailsRepoUseCase
import com.sayed.samir.dalil.domain.remote.usecases.hadith.hadith_details.HadithDetailsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object HadithRepoModule {
    @Singleton
    @Provides
    fun provideHadithBookUseCase(hadithBook: HadithBooksRepo): HadithBooksRepoUseCase =
        HadithBooksUseCase(hadithBook)

    @Singleton
    @Provides
    fun provideHadithDetailsUseCase(hadithDetailsRepo: HadithDetailsRepo): HadithDetailsRepoUseCase =
        HadithDetailsUseCase(hadithDetailsRepo)
}