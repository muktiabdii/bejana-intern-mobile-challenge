package com.example.takehomechallenge.muktiabdisyukur.data.repository

import com.example.takehomechallenge.muktiabdisyukur.data.local.mapper.FavoriteCharacterMapper
import com.example.takehomechallenge.muktiabdisyukur.data.local.source.FavoriteLocalDataSource
import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character
import com.example.takehomechallenge.muktiabdisyukur.domain.repository.FavoriteRepository

class FavoriteRepositoryImpl(private val localDataSource: FavoriteLocalDataSource) : FavoriteRepository {

    override suspend fun getFavoriteCharacters(): Result<List<Character>> {
        return try {
            val entities = localDataSource.getFavoriteCharacters()
            val characters = entities.map { FavoriteCharacterMapper.toDomain(it) }
            Result.success(characters)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun addFavorite(character: Character) {
        localDataSource.addFavorite(
            FavoriteCharacterMapper.toEntity(character)
        )
    }

    override suspend fun removeFavorite(id: Int) {
        localDataSource.removeFavorite(id)
    }

    override suspend fun isFavorite(id: Int): Boolean {
        return localDataSource.isFavorite(id)
    }
}