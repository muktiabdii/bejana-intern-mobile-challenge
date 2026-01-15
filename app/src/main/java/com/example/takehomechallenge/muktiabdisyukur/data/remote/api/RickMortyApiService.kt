package com.example.takehomechallenge.muktiabdisyukur.data.remote.api

import com.example.takehomechallenge.muktiabdisyukur.data.remote.dto.CharacterDto
import com.example.takehomechallenge.muktiabdisyukur.data.remote.dto.CharacterResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RickMortyApiService {

    @GET("character")
    suspend fun getCharacters(
        @Query("page") page: Int
    ): CharacterResponseDto

    @GET("character/{id}")
    suspend fun getDetailCharacter(
        @Path("id") id: Int
    ): CharacterDto

    @GET("character")
    suspend fun searchCharacters(
        @Query("name") name: String,
        @Query("page") page: Int
    ): CharacterResponseDto
}