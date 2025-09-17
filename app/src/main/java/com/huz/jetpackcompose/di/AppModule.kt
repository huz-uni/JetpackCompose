package com.huz.jetpackcompose.di

import com.huz.jetpackcompose.data.repository.DummyRepository
import com.huz.jetpackcompose.data.repository.DummyRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class) // This module will live as long as the application
abstract class AppModule {

    @Binds
    @Singleton // Ensures a single instance of the repository throughout the app
    abstract fun bindDummyRepository(impl: DummyRepositoryImpl): DummyRepository
    
    // You can add other provides/binds methods here for other dependencies later
}
