package com.example.takehomechallenge.muktiabdisyukur.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.character.GetCharactersUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HomeScreenUiState(
    val isLoading: Boolean = false,
    val characters: List<Character> = emptyList(),
    val error: String? = null,
    val currentPage: Int = 1,
    val isEndReached: Boolean = false
)

class HomeScreenViewModel(private val getCharactersUseCase: GetCharactersUseCase): ViewModel() {

    private val _uiState = MutableStateFlow(HomeScreenUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadCharacters()
    }

    fun loadCharacters() {
        if (_uiState.value.isLoading || _uiState.value.isEndReached) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            val result = getCharactersUseCase(_uiState.value.currentPage)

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
