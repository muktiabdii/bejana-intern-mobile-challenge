package com.example.takehomechallenge.muktiabdisyukur.presentation.search

import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.character.SearchCharactersUseCase
import io.mockk.mockk
import junit.framework.TestCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SearchViewModelTest {

    private val useCase: SearchCharactersUseCase = mockk()
    private lateinit var viewModel: SearchViewModel

    @Before
    fun setup() {
        viewModel = SearchViewModel(useCase)
    }

    @Test
    fun `empty search query clears characters`() = runTest {
        viewModel.onSearch("")

        val uiState = viewModel.uiState.first()
        TestCase.assertEquals(emptyList<Character>(), uiState.characters)
        TestCase.assertEquals(false, uiState.isLoading)
    }
}