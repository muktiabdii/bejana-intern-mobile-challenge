package com.example.takehomechallenge.muktiabdisyukur.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.GetCharactersUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.GetDetailCharacterUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.SearchCharactersUseCase
import com.example.takehomechallenge.muktiabdisyukur.presentation.detail.DetailCharacterViewModel
import com.example.takehomechallenge.muktiabdisyukur.presentation.home.HomeScreenViewModel
import com.example.takehomechallenge.muktiabdisyukur.presentation.search.SearchViewModel

class ViewModelFactory(
    private val getCharactersUseCase: GetCharactersUseCase,
    private val getDetailCharacterUseCase: GetDetailCharacterUseCase,
    private val searchCharactersUseCase: SearchCharactersUseCase
): ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T: ViewModel> create(
        modelClass: Class<T>,
        extras: CreationExtras
    ): T {
        return when {
            modelClass.isAssignableFrom(HomeScreenViewModel::class.java) -> {
                HomeScreenViewModel(getCharactersUseCase) as T
            }

            modelClass.isAssignableFrom(DetailCharacterViewModel::class.java) -> {
                DetailCharacterViewModel(getDetailCharacterUseCase) as T
            }

            modelClass.isAssignableFrom(SearchViewModel::class.java) -> {
                SearchViewModel(searchCharactersUseCase) as T
            }

            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}