package com.example.takehomechallenge.muktiabdisyukur.domain.usecase

import com.example.takehomechallenge.muktiabdisyukur.domain.repository.CharacterRepository

class GetDetailCharacterUseCase(private val repository: CharacterRepository) {
    suspend operator fun invoke(id: Int) =
        repository.getDetailCharacter(id)
}