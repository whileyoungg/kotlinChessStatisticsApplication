package com.example.chesstracker.data

import Opening

enum class GameResult {
    WIN, LOSS, DRAW
}
data class AnalyzedGame(
    val opening: Opening?,
    val result: GameResult
)