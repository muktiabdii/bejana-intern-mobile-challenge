package com.example.takehomechallenge.muktiabdisyukur.domain.usecase.character


import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character
import com.example.takehomechallenge.muktiabdisyukur.domain.repository.CharacterRepository

class SearchCharactersUseCase(private val repository: CharacterRepository) {
    suspend operator fun invoke(name: String, page: Int): Result<List<Character>> {
        return repository.searchCharacters(name, page)
    }
}