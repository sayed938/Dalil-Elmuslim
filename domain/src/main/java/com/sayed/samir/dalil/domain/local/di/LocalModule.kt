package com.sayed.samir.dalil.domain.local.di

import com.sayed.samir.dalil.domain.local.repo.SuraLocalRepo
import com.sayed.samir.dalil.domain.local.usecase.getCustom.GetCustomSuraUseCase
import com.sayed.samir.dalil.domain.local.usecase.getCustom.GetCustomSuraUseCaseRepo
import com.sayed.samir.dalil.domain.local.usecase.getMoshaf.LocalSuraRepoUseCase
import com.sayed.samir.dalil.domain.local.usecase.getMoshaf.LocalSuraUseCase
import com.sayed.samir.dalil.domain.local.usecase.insertMoshaf.InsertLocalSuraUseCaseRepo
import com.sayed.samir.dalil.domain.local.usecase.insertMoshaf.InsertSuraUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LocalModule {
    @Singleton
    @Provides
    fun provideCustomSuraUseCase(sura: SuraLocalRepo): GetCustomSuraUseCaseRepo{
        return GetCustomSuraUseCase(sura)
    }
    @Singleton
    @Provides
    fun provideGetAllSuraUseCase(sura: SuraLocalRepo): LocalSuraRepoUseCase{
        return LocalSuraUseCase(sura)
    }

    @Singleton
    @Provides
    fun provideInsertSuraUseCase(sura: SuraLocalRepo): InsertLocalSuraUseCaseRepo{
        return InsertSuraUseCase(sura)
    }
}


