package com.example.takehomechallenge.muktiabdisyukur.domain.usecase

import com.example.takehomechallenge.muktiabdisyukur.domain.model.CharacterStatus
import com.example.takehomechallenge.muktiabdisyukur.domain.repository.CharacterRepository
import com.example.takehomechallenge.muktiabdisyukur.domain.usecase.character.SearchCharactersUseCase
import com.example.takehomechallenge.muktiabdisyukur.domain.model.Character
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class SearchCharactersUseCaseTest {

    private val repository: CharacterRepository = mockk()
    private lateinit var useCase: SearchCharactersUseCase

    @Before
    fun setup() {
        useCase = SearchCharactersUseCase(repository)
    }

    @Test
    fun `search returns list of characters successfully`() = runBlocking {
        val expectedList = listOf(
            Character(1, "Rick", CharacterStatus.ALIVE, "Human", "Male", "Earth", "Earth", "")
        )
        coEvery { repository.searchCharacters("Rick", 1) } returns Result.success(expectedList)

        val result = useCase.invoke("Rick", 1)
        assertTrue(result.isSuccess)
        assertEquals(expectedList, result.getOrNull())
    }

    @Test
    fun `search returns failure`() = runBlocking {
        val exception = RuntimeException("Network error")
        coEvery { repository.searchCharacters("Morty", 1) } returns Result.failure(exception)

        val result = useCase.invoke("Morty", 1)
        assertTrue(result.isFailure)
        assertEquals("Network error", result.exceptionOrNull()?.message)
    }
}
