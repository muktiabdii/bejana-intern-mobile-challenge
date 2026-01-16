package com.example.takehomechallenge.muktiabdisyukur.domain.repository

import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character

interface FavoriteRepository {

    suspend fun getFavoriteCharacters(): Result<List<Character>>
    suspend fun addFavorite(character: Character)
    suspend fun removeFavorite(id: Int)
    suspend fun isFavorite(id: Int): Boolean
}