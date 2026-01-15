package com.example.takehomechallenge.muktiabdisyukur.domain.usecase

import com.example.takehomechallenge.muktiabdisyukur.domain.repository.CharacterRepository

class GetCharactersUseCase(private val repository: CharacterRepository) {
    suspend operator fun invoke(page: Int) =
        repository.getCharacters(page)
}