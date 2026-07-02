package com.example.gameapplication.data.core.di

import com.example.gameapplication.data.repository.GameRepository
import com.example.gameapplication.data.repository.HistoryRepository
import com.example.gameapplication.data.repository.HomeRepository
import com.example.gameapplication.data.repository.SignInRepository
import com.example.gameapplication.data.repository.SignUpRepository
import com.example.gameapplication.data.repository.UserInfoRepository
import com.example.gameapplication.domain.repositoryImpl.GameRepositoryImpl
import com.example.gameapplication.domain.repositoryImpl.HistoryRepositoryImpl
import com.example.gameapplication.domain.repositoryImpl.HomeRepositoryImpl
import com.example.gameapplication.domain.repositoryImpl.SignInRepositoryImpl
import com.example.gameapplication.domain.repositoryImpl.SignUpRepositoryImpl
import com.example.gameapplication.domain.repositoryImpl.UserInfoRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindHomeRepository(
        homeRepositoryImpl: HomeRepositoryImpl
    ): HomeRepository

    @Binds
    @Singleton
    abstract fun bindSignInRepository(
        signInRepositoryImpl: SignInRepositoryImpl
    ): SignInRepository

    @Binds
    @Singleton
    abstract fun bindSignUpRepository(
        signUpRepositoryImpl: SignUpRepositoryImpl
    ): SignUpRepository

    @Binds
    @Singleton
    abstract fun bindUserinfoRepository(
        userInfoRepositoryImpl: UserInfoRepositoryImpl
    ): UserInfoRepository

    @Binds
    @Singleton
    abstract fun bindGameRepository(
        gameRepositoryImpl: GameRepositoryImpl
    ): GameRepository

    @Binds
    @Singleton
    abstract fun bindHistoryRepository(
        historyRepositoryImpl: HistoryRepositoryImpl
    ): HistoryRepository

}