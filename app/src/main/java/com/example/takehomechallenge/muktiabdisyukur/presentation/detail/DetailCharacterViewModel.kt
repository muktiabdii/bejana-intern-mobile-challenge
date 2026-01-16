package com.example.takehomechallenge.muktiabdisyukur.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.character.GetDetailCharacterUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.favorite.AddFavoriteUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.favorite.IsFavoriteUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.favorite.RemoveFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DetailCharacterUiState(
    val isLoading: Boolean = false,
    val character: Character? = null,
    val isFavorite: Boolean = false,
    val error: String? = null
)

class DetailCharacterViewModel(
    private val getDetailCharacterUseCase: GetDetailCharacterUseCase,
    private val addFavoriteUseCase: AddFavoriteUseCase,
    private val removeFavoriteUseCase: RemoveFavoriteUseCase,
    private val isFavoriteUseCase: IsFavoriteUseCase
): ViewModel() {

    private val _uiState = MutableStateFlow(DetailCharacterUiState())
    val uiState = _uiState.asStateFlow()

    fun addFavorite(character: Character) {
        viewModelScope.launch {
            addFavoriteUseCase(character)
            checkIsFavorite(character.id)
        }
    }

    fun removeFavorite(id: Int) {
        viewModelScope.launch {
            removeFavoriteUseCase(id)
            checkIsFavorite(id)
        }
    }

    fun checkIsFavorite(id: Int) {
        viewModelScope.launch {
            val isFavorite = isFavoriteUseCase(id)
            _uiState.update {
                it.copy(isFavorite = isFavorite)
            }
        }
    }

    fun loadCharacter(id: Int) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            val result = getDetailCharacterUseCase(id)

            result
                .onSuccess { character ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            character = character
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