package com.example.simpleapi.ui

import com.example.moviesapp.data.model.MoviesResponse
import com.example.simpleapi.domain.GetMoviesUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import io.mockk.unmockkAll
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class MovieViewModelTest {
    private val mockGetMoviesUseCase: GetMoviesUseCase = mockk()
    private val mockMoviesResponse: MoviesResponse = mockk()
    private lateinit var subject: MovieViewModel

    @Before
    fun setUp() {
        subject = MovieViewModel(mockGetMoviesUseCase)
    }

    @After
    fun tearDown() {
        unmockkAll()
    }

    @Test
    fun loadMovie_success_returnsResponse() {
        coEvery { mockGetMoviesUseCase() } returns mockMoviesResponse

        subject.loadMovie()

        coVerify { mockGetMoviesUseCase() }
        assertEquals(UiState.Success(mockMoviesResponse), subject.movieResponse.value)
    }

    @Test
    fun loadMovie_fail_returnError() {
        val errorMessage = "Network error"
        coEvery { mockGetMoviesUseCase() } throws Exception(errorMessage)

        subject.loadMovie()

        coVerify { mockGetMoviesUseCase() }
        assertEquals(UiState.Error(errorMessage), subject.movieResponse.value)
    }

    @Test
    fun init_returnLoading() {
        assertEquals(UiState.Loading, subject.movieResponse.value)
    }
}