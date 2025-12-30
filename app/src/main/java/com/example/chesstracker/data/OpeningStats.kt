package com.example.chesstracker.data

import Opening

data class OpeningStats(
    val opening: Opening,
    val totalGamesPlayed: Int,
    val totalWins: Int,
    val totalLosses: Int,
    val totalDraws: Int,
)
