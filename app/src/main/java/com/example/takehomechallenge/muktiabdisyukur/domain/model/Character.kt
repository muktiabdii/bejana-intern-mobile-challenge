package com.example.takehomechallenge.muktiabdisyukur.domain.model

data class Character(
    val id: Int,
    val name: String,
    val status: CharacterStatus,
    val species: String,
    val gender: String,
    val originName: String,
    val locationName: String,
    val image: String,
)

enum class CharacterStatus { ALIVE, DEAD, UNKNOWN }
