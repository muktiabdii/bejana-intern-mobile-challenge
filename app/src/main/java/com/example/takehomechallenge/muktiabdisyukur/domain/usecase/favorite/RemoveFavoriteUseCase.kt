package com.example.takehomechallenge.muktiabdisyukur.domain.usecase.favorite

import com.example.takehomechallenge.muktiabdisyukur.domain.repository.FavoriteRepository

class RemoveFavoriteUseCase(private val repository: FavoriteRepository) {
    suspend operator fun invoke(id: Int) {
        return repository.removeFavorite(id)
    }
}