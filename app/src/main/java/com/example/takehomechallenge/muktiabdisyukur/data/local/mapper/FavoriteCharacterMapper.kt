package com.example.takehomechallenge.muktiabdisyukur.data.local.mapper

import com.example.takehomechallenge.muktiabdisyukur.data.local.room.entity.FavoriteCharacterEntity
import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character
import com.example.takehomechallenge.muktiabdisyukur.domain.model.CharacterStatus

object FavoriteCharacterMapper {

    fun toDomain(entity: FavoriteCharacterEntity): Character =
        Character(
            id = entity.id,
            name = entity.name,
            image = entity.image,
            species = entity.species,
            gender = entity.gender,
            status = when (entity.status) {
                "Alive" -> CharacterStatus.ALIVE
                "Dead" -> CharacterStatus.DEAD
                else -> CharacterStatus.UNKNOWN
            },
            originName = entity.originName,
            locationName = entity.locationName
        )

    fun toEntity(domain: Character): FavoriteCharacterEntity =
        FavoriteCharacterEntity(
            id = domain.id,
            name = domain.name,
            image = domain.image,
            species = domain.species,
            gender = domain.gender,
            status = when (domain.status) {
                CharacterStatus.ALIVE -> "Alive"
                CharacterStatus.DEAD -> "Dead"
                else -> "Unknown"
            },
            originName = domain.originName,
            locationName = domain.locationName
        )
}
