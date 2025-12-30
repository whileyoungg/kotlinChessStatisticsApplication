package com.example.chesstracker.data

import Opening
import com.squareup.moshi.Json

data class PlayerGames(
    val games: List<Game>

)
data class Game(
    val url: String,
    val pgn: String,
    val white: Player,
    val black: Player,
    @Json(name = "time_class")
    val timeClass: String? = "unknown",
    var gambit: Opening?,
    )
data class Player(
    val rating: Int,
    var result: String,
    val username: String
)
