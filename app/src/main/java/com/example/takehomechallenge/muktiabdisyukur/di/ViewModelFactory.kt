package com.example.takehomechallenge.muktiabdisyukur.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.character.GetCharactersUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.character.GetDetailCharacterUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.character.SearchCharactersUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.favorite.AddFavoriteUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.favorite.GetFavoriteCharactersUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.favorite.IsFavoriteUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.favorite.RemoveFavoriteUseCase
import com.example.takehomechallenge.muktiabdisyukur.presentation.detail.DetailCharacterViewModel
import com.example.takehomechallenge.muktiabdisyukur.presentation.favorite.FavoriteViewModel
import com.example.takehomechallenge.muktiabdisyukur.presentation.home.HomeScreenViewModel
import com.example.takehomechallenge.muktiabdisyukur.presentation.search.SearchViewModel

class ViewModelFactory(
    private val getCharactersUseCase: GetCharactersUseCase,
    private val getDetailCharacterUseCase: GetDetailCharacterUseCase,
    private val searchCharactersUseCase: SearchCharactersUseCase,
    private val getFavoriteCharactersUseCase: GetFavoriteCharactersUseCase,
    private val addFavoriteUseCase: AddFavoriteUseCase,
    private val removeFavoriteUseCase: RemoveFavoriteUseCase,
    private val isFavoriteUseCase: IsFavoriteUseCase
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
                DetailCharacterViewModel(
                    getDetailCharacterUseCase,
                    addFavoriteUseCase,
                    removeFavoriteUseCase,
                    isFavoriteUseCase
                ) as T
            }

            modelClass.isAssignableFrom(SearchViewModel::class.java) -> {
                SearchViewModel(searchCharactersUseCase) as T
            }

            modelClass.isAssignableFrom(FavoriteViewModel::class.java) -> {
                FavoriteViewModel(getFavoriteCharactersUseCase) as T
            }

            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}