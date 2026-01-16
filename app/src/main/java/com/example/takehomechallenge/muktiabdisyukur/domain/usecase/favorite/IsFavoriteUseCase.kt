package com.example.takehomechallenge.muktiabdisyukur.domain.usecase.favorite

import com.example.takehomechallenge.muktiabdisyukur.domain.repository.FavoriteRepository

class IsFavoriteUseCase(private val repository: FavoriteRepository) {
    suspend operator fun invoke(id: Int): Boolean {
        return repository.isFavorite(id)
    }
}