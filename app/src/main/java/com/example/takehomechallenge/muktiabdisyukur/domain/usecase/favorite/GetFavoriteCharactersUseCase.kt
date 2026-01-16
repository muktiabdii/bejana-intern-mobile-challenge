package com.example.takehomechallenge.muktiabdisyukur.domain.usecase.favorite

import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character
import com.example.takehomechallenge.muktiabdisyukur.domain.repository.FavoriteRepository

class GetFavoriteCharactersUseCase(private val repository: FavoriteRepository) {
    suspend operator fun invoke(): Result<List<Character>> {
        return repository.getFavoriteCharacters()
    }
}