package com.example.takehomechallenge.muktiabdisyukur.data.remote.mapper

import com.example.takehomechallenge.muktiabdisyukur.data.remote.dto.CharacterDto
import com.example.takehomechallenge.muktiabdisyukur.domain.model.CharacterStatus
import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character


fun CharacterDto.toDomain(): Character {
    return Character(
        id = id,
        name = name,
        species = species,
        gender = gender,
        status = when (status) {
            "Alive" -> CharacterStatus.ALIVE
            "Dead" -> CharacterStatus.DEAD
            else -> CharacterStatus.UNKNOWN
        },
        originName = origin.name,
        locationName = location.name,
        image = image
    )
}