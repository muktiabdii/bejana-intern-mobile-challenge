package com.example.takehomechallenge.muktiabdisyukur.data.remote.dto

data class CharacterDto(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val gender: String,
    val origin: OriginDto,
    val location: LocationDto,
    val image: String,
)