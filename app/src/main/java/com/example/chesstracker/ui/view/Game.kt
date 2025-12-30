package com.example.chesstracker.ui.view

import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.chesstracker.domain.extractMoves

@Composable
fun Game(
    navController: NavController,
    pgn: String
) {
    val moves = remember(pgn) { extractMoves(pgn) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(Color(0xFF0D1B2A))
    ) {

        Text(
            text = "Game Moves",
            style = MaterialTheme.typography.titleLarge,
            color = Color.White
        )

        Spacer(Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            itemsIndexed(moves.chunked(2)) { index, pair ->

                val isEvenRow = index % 2 == 0
                val backgroundColor = if (isEvenRow) Color(0xFF1B263B) else Color(0xFF0D1B2A)

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(backgroundColor)
                        .padding(vertical = 8.dp, horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    // Move number
                    Text(
                        text = "${index + 1}.",
                        modifier = Modifier.width(40.dp),
                        color = Color(0xFFADB5BD),
                        style = MaterialTheme.typography.bodyLarge
                    )

                    // White move
                    Text(
                        text = pair.getOrNull(0) ?: "",
                        modifier = Modifier.weight(1f),
                        color = Color.White,
                        style = MaterialTheme.typography.bodyLarge
                    )

                    // Black move
                    Text(
                        text = pair.getOrNull(1) ?: "",
                        modifier = Modifier.weight(1f),
                        color = Color(0xFF778DA9),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }
    }

}

