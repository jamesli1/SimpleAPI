package com.example.moviesapp.data.model

import com.example.simpleapi.data.model.Movie

data class MoviesResponse(
    val results: List<Movie>,
)