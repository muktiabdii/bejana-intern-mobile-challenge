package com.example.takehomechallenge.muktiabdisyukur.data.local.room.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.takehomechallenge.muktiabdisyukur.data.local.room.dao.FavoriteCharacterDao
import com.example.takehomechallenge.muktiabdisyukur.data.local.room.entity.FavoriteCharacterEntity

@Database(
    entities = [FavoriteCharacterEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun favoriteCharacterDao(): FavoriteCharacterDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "favorite_characters_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
