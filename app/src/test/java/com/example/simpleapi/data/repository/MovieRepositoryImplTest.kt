package com.example.simpleapi.data.repository

import com.example.moviesapp.data.model.MoviesResponse
import com.example.simpleapi.data.api.ApiService
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import io.mockk.unmockkAll
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test

class MovieRepositoryImplTest {
    private val mockApiService: ApiService = mockk()
    private val mockMoviesResponse: MoviesResponse = mockk()
    private lateinit var subject: MovieRepositoryImpl

    @Before
    fun setUp() {
        subject = MovieRepositoryImpl(mockApiService)
    }

    @After
    fun tearDown() {
        unmockkAll()
    }

    @Test
    fun getMovie_makeGetMoviesApiCall() = runTest {
        coEvery { mockApiService.getMovies(1) } returns mockMoviesResponse
        subject.getMovie()

        coVerify { mockApiService.getMovies(1) }
    }

}