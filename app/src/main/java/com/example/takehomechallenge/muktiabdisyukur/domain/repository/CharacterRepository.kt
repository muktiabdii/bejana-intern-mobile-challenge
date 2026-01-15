package com.example.takehomechallenge.muktiabdisyukur.domain.repository

import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character

interface CharacterRepository {

    suspend fun getCharacters(page: Int): Result<List<Character>>
    suspend fun getDetailCharacter(id: Int): Result<Character>
    suspend fun searchCharacters(name: String, page: Int): Result<List<Character>>
}