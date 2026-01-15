package com.example.takehomechallenge.muktiabdisyukur.data.repository

import com.example.takehomechallenge.muktiabdisyukur.data.remote.api.RickMortyApiService
import com.example.takehomechallenge.muktiabdisyukur.data.remote.mapper.toDomain
import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character
import com.example.takehomechallenge.muktiabdisyukur.domain.repository.CharacterRepository

class CharacterRepositoryImpl(
    private val apiService: RickMortyApiService
): CharacterRepository {

    override suspend fun getCharacters(page: Int): Result<List<Character>> {
        return try {
            val response = apiService.getCharacters(page)
            val characters = response.results.map { it.toDomain() }
            Result.success(characters)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getDetailCharacter(id: Int): Result<Character> {
        return try {
            val character = apiService.getDetailCharacter(id)
            Result.success(character.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun searchCharacters(name: String, page: Int): Result<List<Character>> {
        return try {
            val response = apiService.searchCharacters(name, page)
            val characters = response.results.map { it.toDomain() }
            Result.success(characters)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}