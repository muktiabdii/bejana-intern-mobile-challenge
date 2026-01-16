package com.example.takehomechallenge.muktiabdisyukur.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.GetDetailCharacterUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DetailCharacterUiState(
    val isLoading: Boolean = false,
    val character: Character? = null,
    val error: String? = null
)

class DetailCharacterViewModel(private val getDetailCharacterUseCase: GetDetailCharacterUseCase): ViewModel() {

    private val _uiState = MutableStateFlow(DetailCharacterUiState())
    val uiState = _uiState.asStateFlow()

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