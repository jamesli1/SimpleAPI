package com.example.simpleapi.data.api

import com.example.moviesapp.data.model.MoviesResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("popular")
    suspend fun getMovies(
        @Query("page") pageNumber: Int,
        @Query("api_key") apiKey: String = "65e856955eb7c956ea83c25003ef0546"
    ): MoviesResponse
}