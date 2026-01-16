package com.example.takehomechallenge.muktiabdisyukur.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.takehomechallenge.muktiabdisyukur.data.local.room.entity.FavoriteCharacterEntity

@Dao
interface FavoriteCharacterDao {

    @Query("SELECT * FROM favorite_characters")
    suspend fun getFavoriteCharacters(): List<FavoriteCharacterEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(character: FavoriteCharacterEntity)

    @Query("DELETE FROM favorite_characters WHERE id = :id")
    suspend fun removeFavorite(id: Int)

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_characters WHERE id = :id)")
    suspend fun isFavorite(id: Int): Boolean
}
