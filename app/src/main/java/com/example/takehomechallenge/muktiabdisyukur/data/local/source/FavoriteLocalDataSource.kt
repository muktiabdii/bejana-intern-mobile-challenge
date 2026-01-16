package com.example.takehomechallenge.muktiabdisyukur.data.local.source

import com.example.takehomechallenge.muktiabdisyukur.data.local.room.dao.FavoriteCharacterDao
import com.example.takehomechallenge.muktiabdisyukur.data.local.room.entity.FavoriteCharacterEntity

class FavoriteLocalDataSource(private val dao: FavoriteCharacterDao) {

    suspend fun getFavoriteCharacters() = dao.getFavoriteCharacters()
    suspend fun addFavorite(character: FavoriteCharacterEntity) = dao.addFavorite(character)
    suspend fun removeFavorite(id: Int) = dao.removeFavorite(id)
    suspend fun isFavorite(id: Int) = dao.isFavorite(id)
}