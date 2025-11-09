package com.example.simpleapi.di

import com.example.simpleapi.data.api.ApiService
import com.example.simpleapi.data.repository.MovieRepository
import com.example.simpleapi.data.repository.MovieRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)

class AppModule {

    @Provides
    fun provideMovieRepository(apiService: ApiService): MovieRepository {
        return MovieRepositoryImpl(apiService)
    }
}