package com.example.chesstracker.domain

import com.example.chesstracker.domain.PlayerRepository
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import kotlin.test.DefaultAsserter.assertEquals

class PlayerRepositoryTest {
    @get:Rule

    private lateinit var repository: PlayerRepository

    @Before
    fun setup() {
        repository = PlayerRepository
    }

    @After
    fun tearDown() {
    }

    @Test
    fun `PlayerRepository`() = runTest {




        val result = repository.search(
            "ocevn"
        )

        assertEquals("ocevn", result?.username)
    }
    @Test
    fun `games`() = runTest {




        val result = repository.playerGames(
            "ocevn",2025,"12"
        )

        assertEquals("ocevn", result?.games?.first()?.pgn)
    }
    @Test
    fun `archives`() = runTest {




        val result = repository.playerArchives(
            "ocevn"
        )

        assertEquals("ocevn", result)
    }
}