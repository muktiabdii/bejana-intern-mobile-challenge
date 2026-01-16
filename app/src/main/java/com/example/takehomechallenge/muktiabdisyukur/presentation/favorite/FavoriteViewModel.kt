package com.example.takehomechallenge.muktiabdisyukur.presentation.favorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.favorite.GetFavoriteCharactersUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class FavoriteUiState(
    val isLoading: Boolean = false,
    val favorites: List<Character> = emptyList(),
    val error: String? = null,
)

class FavoriteViewModel(private val getFavoriteCharactersUseCase: GetFavoriteCharactersUseCase, ): ViewModel() {

    private val _uiState = MutableStateFlow(FavoriteUiState())
    val uiState = _uiState.asStateFlow()

    fun loadFavorites() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            val result = getFavoriteCharactersUseCase()
            result
                .onSuccess { characters ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            favorites = characters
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