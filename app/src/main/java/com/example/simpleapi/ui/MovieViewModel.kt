package com.example.simpleapi.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moviesapp.data.model.MoviesResponse
import com.example.simpleapi.domain.GetMoviesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieViewModel @Inject constructor(
    private val getMoviesUseCase: GetMoviesUseCase
) : ViewModel() {
    private val _movieResponse = MutableStateFlow<UiState<MoviesResponse>>(UiState.Loading)
    val movieResponse: StateFlow<UiState<MoviesResponse>> = _movieResponse.asStateFlow()

    fun loadMovie() {
        viewModelScope.launch {
            try {
                val response = getMoviesUseCase()
                _movieResponse.value = UiState.Success(response)
            } catch (e: Exception) {
                _movieResponse.value = UiState.Error(e.message)
            }
        }
    }
}