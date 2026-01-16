package com.example.takehomechallenge.muktiabdisyukur.presentation.favorite

import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character
import com.example.takehomechallenge.muktiabdisyukur.domain.model.CharacterStatus
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.favorite.GetFavoriteCharactersUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.test.resetMain
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class FavoriteViewModelTest {

    private val getFavoriteCharactersUseCase: GetFavoriteCharactersUseCase = mockk()
    private lateinit var viewModel: FavoriteViewModel

    // Dispatcher untuk testing coroutine
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        // Set Main dispatcher ke test dispatcher supaya viewModelScope bisa jalan di unit test
        Dispatchers.setMain(testDispatcher)
        viewModel = FavoriteViewModel(getFavoriteCharactersUseCase)
    }

    @After
    fun tearDown() {
        // Reset Main dispatcher setelah test
        Dispatchers.resetMain()
    }

    @Test
    fun `initial uiState is empty and not loading`() = runTest {
        val uiState = viewModel.uiState.first()
        Assert.assertEquals(false, uiState.isLoading)
        Assert.assertEquals(emptyList<Character>(), uiState.favorites)
        Assert.assertEquals(null, uiState.error)
    }

    @Test
    fun `loadFavorites updates uiState with characters on success`() = runTest {
        val favoriteList = listOf(
            Character(
                id = 1,
                name = "Rick",
                status = CharacterStatus.ALIVE,
                species = "Human",
                gender = "Male",
                originName = "Earth",
                locationName = "Earth",
                image = ""
            )
        )

        // Mock hasil usecase sukses
        coEvery { getFavoriteCharactersUseCase() } returns Result.success(favoriteList)

        viewModel.loadFavorites()
        // Jalankan semua coroutine sampai selesai
        testDispatcher.scheduler.advanceUntilIdle()

        val uiState = viewModel.uiState.first()
        Assert.assertEquals(false, uiState.isLoading)
        Assert.assertEquals(favoriteList, uiState.favorites)
        Assert.assertEquals(null, uiState.error)
    }

    @Test
    fun `loadFavorites updates uiState with error on failure`() = runTest {
        val exception = RuntimeException("Failed to load")

        // Mock hasil usecase gagal
        coEvery { getFavoriteCharactersUseCase() } returns Result.failure(exception)

        viewModel.loadFavorites()
        // Jalankan semua coroutine sampai selesai
        testDispatcher.scheduler.advanceUntilIdle()

        val uiState = viewModel.uiState.first()
        Assert.assertEquals(false, uiState.isLoading)
        Assert.assertEquals(emptyList<Character>(), uiState.favorites)
        Assert.assertEquals("Failed to load", uiState.error)
    }
}
