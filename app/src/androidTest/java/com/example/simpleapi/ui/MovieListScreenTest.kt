package com.example.simpleapi.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.moviesapp.data.model.MoviesResponse
import com.example.simpleapi.data.model.Movie
import com.example.simpleapi.domain.GetMoviesUseCase
import com.example.simpleapi.ui.theme.SimpleAPITheme
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.suspendCancellableCoroutine
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class MovieListScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    private lateinit var getMoviesUseCase: GetMoviesUseCase
    private lateinit var viewModel: MovieViewModel

    @Before
    fun setup() {
        getMoviesUseCase = mockk(relaxed = true)
        viewModel = MovieViewModel(getMoviesUseCase)
    }

    @Test
    fun loading_showsNoList_initially() {
        coEvery { getMoviesUseCase.invoke() } coAnswers {
            suspendCancellableCoroutine { }
        }

        composeRule.setContent {
            SimpleAPITheme { MovieListScreen(viewModel = viewModel) }
        }

        composeRule.onNodeWithText("Interstellar").assertIsNotDisplayed()
        composeRule.onNodeWithText("Inception").assertIsNotDisplayed()
    }

    @Test
    fun success_showsMovieTitles() {
        val movies = listOf(
            Movie(title = "Interstellar", posterPath = "/interstellar.jpg"),
            Movie(title = "Inception", posterPath = "/inception.jpg")
        )
        coEvery { getMoviesUseCase.invoke() } returns MoviesResponse(results = movies)

        composeRule.setContent {
            SimpleAPITheme { MovieListScreen(viewModel = viewModel) }
        }

        composeRule.onNodeWithText("Interstellar").assertIsDisplayed()
        composeRule.onNodeWithText("Inception").assertIsDisplayed()
    }

    @Test
    fun error_showsNoList() {
        coEvery { getMoviesUseCase.invoke() } throws Exception("error")

        composeRule.setContent {
            SimpleAPITheme { MovieListScreen(viewModel = viewModel) }
        }

        composeRule.onNodeWithText("Interstellar").assertIsNotDisplayed()
        composeRule.onNodeWithText("Inception").assertIsNotDisplayed()
    }
}