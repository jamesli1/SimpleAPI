package com.example.simpleapi.domain

import com.example.moviesapp.data.model.MoviesResponse
import com.example.simpleapi.data.repository.MovieRepository
import javax.inject.Inject

class GetMoviesUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(): MoviesResponse {
        return repository.getMovie()
    }
}