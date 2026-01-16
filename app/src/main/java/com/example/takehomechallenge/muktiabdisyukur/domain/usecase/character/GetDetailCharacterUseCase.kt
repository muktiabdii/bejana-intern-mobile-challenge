package com.example.takehomechallenge.muktiabdisyukur.domain.usecase.character

import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character
import com.example.takehomechallenge.muktiabdisyukur.domain.repository.CharacterRepository

class GetDetailCharacterUseCase(private val repository: CharacterRepository) {
    suspend operator fun invoke(id: Int): Result<Character> {
        return repository.getDetailCharacter(id)
    }
}