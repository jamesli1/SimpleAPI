package com.example.simpleapi.domain

import com.example.moviesapp.data.model.MoviesResponse
import com.example.simpleapi.data.repository.MovieRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import io.mockk.unmockkAll
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test

class GetMoviesUseCaseTest {

    private val mockRepository: MovieRepository = mockk()
    private val mockMoviesResponse: MoviesResponse = mockk()
    private lateinit var subject: GetMoviesUseCase

    @Before
    fun setUp() {
        subject = GetMoviesUseCase(mockRepository)
    }

    @After
    fun tearDown() {
        unmockkAll()
    }

    @Test
    fun invoke_callGetMovie() = runTest {
        coEvery { mockRepository.getMovie() } returns mockMoviesResponse

        subject.invoke()

        coVerify { mockRepository.getMovie() }

    }
}