package com.example.takehomechallenge.muktiabdisyukur.domain.usecase.character

import com.example.takehomechallenge.muktiabdisyukur.domain.repository.CharacterRepository
import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character

class GetCharactersUseCase(private val repository: CharacterRepository) {
    suspend operator fun invoke(page: Int): Result<List<Character>> {
        return repository.getCharacters(page)
    }
}
