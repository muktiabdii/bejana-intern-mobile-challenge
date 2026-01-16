package com.example.takehomechallenge.muktiabdisyukur.domain.usecase.favorite

import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character
import com.example.takehomechallenge.muktiabdisyukur.domain.repository.FavoriteRepository

class AddFavoriteUseCase(private val repository: FavoriteRepository) {
    suspend operator fun invoke(character: Character) {
        return repository.addFavorite(character)
    }
}