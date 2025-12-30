package com.example.chesstracker.ui.viewmodel

import Opening
import com.example.chesstracker.data.Game
import com.example.chesstracker.data.Player
import com.example.chesstracker.domain.PlayerRepository
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SearchViewModelTest {

    private lateinit var viewModel: SearchViewModel

    @Before
    fun setup() {
        viewModel = SearchViewModel()

        viewModel.apply {
            _playerGames.value = listOf(
                fakeGame("rapid", Opening.SICILIAN_DEFENSE),
                fakeGame("blitz", Opening.SICILIAN_DEFENSE),
                fakeGame("rapid", Opening.KINGS_GAMBIT)
            )
        }
    }

    @Test
    fun `specificGames filters by mode and opening`() = runTest {
        val result = viewModel.specificGames(
            mode = "rapid",
            openingName = "SICILIAN_DEFENSE"
        )

        assertEquals(1, result.size)
        assertEquals("rapid", result.first().timeClass)
        assertEquals(Opening.SICILIAN_DEFENSE, result.first().gambit)
    }
}
private fun fakeGame(
    timeClass: String,
    opening: Opening,
    whiteName: String = "ocevn"
) = Game(
    url = "url",
    pgn = "",
    timeClass = timeClass,
    gambit = opening,
    white = Player(2000, "W", whiteName),
    black = Player(2000, "L", "opponent")
)

