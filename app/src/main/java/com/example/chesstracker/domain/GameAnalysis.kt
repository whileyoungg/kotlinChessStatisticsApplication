package com.example.chesstracker.domain

fun extractMoves(pgn: String): List<String> {
    return pgn
        // Remove PGN headers
        .lines()
        .filterNot { it.startsWith("[") }
        .joinToString(" ")
        .replace(Regex("""\{[^}]*\}"""), "")
        .replace(Regex("""\d+\.\.\.|\d+\."""), "")
        .replace(Regex("""1-0|0-1|1/2-1/2"""), "")
        .trim()
        .split(Regex("""\s+"""))
        .filter { move ->
            move.isNotBlank() &&
                    !move.contains("UTC") &&
                    !move.contains("Elo") &&
                    !move.contains("Time") &&
                    !move.contains("https")
        }}

fun firstMoves(moves: List<String>, count: Int = 10): List<String> {
    return moves.take(count)
}
