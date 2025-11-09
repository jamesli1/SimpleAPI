package com.example.simpleapi.data.repository

import com.example.moviesapp.data.model.MoviesResponse
import com.example.simpleapi.data.api.ApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
//    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) : MovieRepository {
    override suspend fun getMovie(): MoviesResponse {
        return withContext(Dispatchers.IO) {
            apiService.getMovies(1)
        }
    }
}