package com.example.chesstracker.ui.view

import android.net.Uri
import android.provider.ContactsContract
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.chesstracker.data.Game
import com.example.chesstracker.data.Player
import com.example.chesstracker.domain.extractMoves
import com.example.chesstracker.navigation.Routes
import com.example.chesstracker.ui.viewmodel.SearchViewModel

@Composable
fun SpecificOpenings(
    navController: NavController,
    viewModel: SearchViewModel,
    mode: String,
    opening: String
) {
    val username by viewModel.nickname.collectAsState()
    val games by viewModel.playerGames.collectAsState()
    println(games)
    println(mode+opening)
    val filteredGames = viewModel.specificGames(mode,opening)

    Log.e("UI", "SpecificOpenings shown with ${filteredGames.size} games")
    Spacer(Modifier.height(16.dp))

    if (filteredGames.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize().background(Color(0xFF0D1B2A)),

        contentAlignment = Alignment.Center
        ) {
            Text("No games found", color = Color.White)
        }
    }else {
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(Color(0xFF0D1B2A)),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filteredGames) { game ->
                GameCard(
                    game = game,
                    username,
                    onClick = {
                        val encodedPgn = Uri.encode(game.pgn)
                        navController.navigate(
                            "${Routes.GAME_VIEW}/${Uri.encode(game.pgn)}"
                        )
                    }
                )
            }
        }
    }
}
@Composable
fun GameCard(
    game: Game,
    nickname: String,
    onClick: () -> Unit
) {
    val moves = remember(game) {
        extractMoves(game.pgn).take(10).joinToString(" ")
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1B263B)
        ),
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            /* Opening */
            Text(
                text = game.gambit?.displayName ?: "Unknown Opening",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White
            )

            Spacer(Modifier.height(6.dp))

            /* Result + Opponent */
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                ResultChip(game,nickname)
                Spacer(Modifier.width(8.dp))

                Text(
                    text = "${game.white.username} vs ${game.black.username}",
                    color = Color(0xFF778DA9),
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(Modifier.height(10.dp))

            /* Moves preview */
            Text(
                text = moves,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                color = Color(0xFFB0C4DE),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
@Composable
fun ResultChip(game: Game, nickname: String) {
    val (text, color) = when (game.usr(nickname).result) {
        "W" -> "WIN" to Color(0xFF4CAF50)
        "L" -> "LOSS" to Color(0xFFE63946)
        else -> "DRAW" to Color(0xFFFFC857)
    }

    Box(
        modifier = Modifier
            .background(color.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = text,
            color = color,
            style = MaterialTheme.typography.labelSmall
        )
    }
}
fun Game.opponentUsername(nickname: String): String =
    if (white.username == nickname) black.username else white.username
fun Game.usr(nickname: String): Player =
    if (white.username == nickname) white else black
private fun getMoves(game:Game) : List<String>{
    return extractMoves(game.pgn)
}