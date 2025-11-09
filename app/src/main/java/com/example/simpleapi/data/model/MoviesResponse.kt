package com.example.moviesapp.data.model

import com.example.simpleapi.data.model.Movie

data class MoviesResponse(
    val page: Int,
    val results: List<Movie>,
    val total_pages: Int,
    val total_results: Int
)