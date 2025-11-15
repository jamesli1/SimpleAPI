package com.example.simpleapi.ui

import com.example.moviesapp.data.model.MoviesResponse

sealed class UiState {
    data object Loading : UiState()
    data class Success(val movies: MoviesResponse) : UiState()
    data class Error(val message: String?) : UiState()
}