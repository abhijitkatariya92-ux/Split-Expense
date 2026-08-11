package com.example.splitshare.di

import com.example.splitshare.data.repository.AuthRepository
import com.example.splitshare.data.repository.AuthRepositoryImpl
import com.example.splitshare.data.repository.ExpenseRepository
import com.example.splitshare.data.repository.ExpenseRepositoryImpl
import com.example.splitshare.data.repository.GroupRepository
import com.example.splitshare.data.repository.GroupRepositoryImpl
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
    abstract fun bindExpenseRepository(
        impl: ExpenseRepositoryImpl
    ): ExpenseRepository

    @Binds
    @Singleton
    abstract fun bindGroupRepository(
        impl: GroupRepositoryImpl
    ): GroupRepository

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        impl: AuthRepositoryImpl
    ): AuthRepository
}
