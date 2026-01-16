package com.example.takehomechallenge.muktiabdisyukur.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.character.SearchCharactersUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SearchUiState(
    val query: String = "",
    val isLoading: Boolean = false,
    val characters: List<Character> = emptyList(),
    val error: String? = null,
    val currentPage: Int = 1,
    val isEndReached: Boolean = false
)

class SearchViewModel(private val searchCharactersUseCase: SearchCharactersUseCase): ViewModel() {

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState = _uiState.asStateFlow()

    fun onSearch(query: String) {
        if(query.isBlank()) {
            _uiState.value = _uiState.value.copy(characters = emptyList())
            return
        }

        _uiState.value = SearchUiState(
            query = query,
            isLoading = false
        )

        loadNextPage()
    }

    fun loadNextPage() {
        if (_uiState.value.isLoading || _uiState.value.isEndReached || _uiState.value.query.isBlank()) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            val result = searchCharactersUseCase(
                name = _uiState.value.query,
                page = _uiState.value.currentPage
            )

            result
                .onSuccess { characters ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            characters = it.characters + characters,
                            currentPage = it.currentPage + 1,
                            isEndReached = characters.isEmpty()
                        )
                    }
                }

                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = throwable.message ?: "Something went wrong"
                        )
                    }
                }
        }
    }
}
