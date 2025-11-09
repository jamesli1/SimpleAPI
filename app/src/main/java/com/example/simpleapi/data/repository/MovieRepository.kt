package com.example.simpleapi.data.repository

import com.example.moviesapp.data.model.MoviesResponse

interface MovieRepository {

    suspend fun getMovie(): MoviesResponse
}