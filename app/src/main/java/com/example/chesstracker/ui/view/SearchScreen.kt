package com.example.chesstracker.ui.view

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.chesstracker.data.OpeningStats
import com.example.chesstracker.navigation.Routes
import com.example.chesstracker.ui.theme.DarkTeal
import com.example.chesstracker.ui.viewmodel.SearchViewModel

@Composable
fun SearchScreen(
    navController: NavController,
    viewModel: SearchViewModel = viewModel()
) {
    val nickname by viewModel.nickname.collectAsState()
    val player by viewModel.player.collectAsState()
    val ratings by viewModel.playerRating.collectAsState()
    val rapidStats by viewModel.openingStatsRapid.collectAsState()
    val blitzStats by viewModel.openingStatsBlitz.collectAsState()
    val bulletStats by viewModel.openingStatsBullet.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val navController = navController
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D1B2A))
            .padding(horizontal = 24.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Chess.com Player Search",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFFE0E1DD)
        )
        Spacer(Modifier.height(24.dp))
        OutlinedTextField(
            value = nickname,
            onValueChange = viewModel::updateNickname,
            label = { Text("Enter username", color = Color(0xFF778DA9)) },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF778DA9),
                unfocusedBorderColor = Color(0xFF415A77),
                cursorColor = Color(0xFF778DA9),
                focusedTextColor = Color(0xFFE0E1DD),
                unfocusedTextColor = Color(0xFFE0E1DD)
            ),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = { viewModel.search(nickname) },
            enabled = nickname.isNotBlank() && !isLoading,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF415A77),
                contentColor = Color(0xFFE0E1DD),
                disabledContainerColor = Color(0xFF1B263B)
            )
        ) {
            Text("Search")
        }
        Spacer(Modifier.height(24.dp))
        if (isLoading) {
            CircularProgressIndicator(color = Color(0xFF778DA9))
            Spacer(Modifier.height(24.dp))
        }
        player?.let { p ->
            InfoCard {
                Text(p.username, style = MaterialTheme.typography.titleLarge, color = Color.White)
                Spacer(Modifier.height(8.dp))
                LabeledText("Status", p.status)
                LabeledText("Followers", p.followers.toString())
                LabeledText("League", p.league ?: "Unknown")
            }
        }
        Spacer(Modifier.height(24.dp))
        ratings?.let { r ->
            InfoCard {
                Text("Ratings", style = MaterialTheme.typography.titleLarge, color = Color.White)
                Spacer(Modifier.height(8.dp))
                LabeledText("Rapid", r.rapid.toString())
                LabeledText("Blitz", r.blitz.toString())
                LabeledText("Bullet", r.bullet.toString())
            }
        }
        Spacer(Modifier.height(16.dp))
        if(!bulletStats.isEmpty() || !rapidStats.isEmpty() || !blitzStats.isEmpty()){
            OpeningStatsTabs(
                rapid = rapidStats,
                blitz = blitzStats,
                bullet = bulletStats,navController,nickname
            )
        }
    }
}
@Composable
private fun OpeningStatsTabs(
    rapid: List<OpeningStats>,
    blitz: List<OpeningStats>,
    bullet: List<OpeningStats>,
    navController: NavController,
    nickname: String
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Rapid", "Blitz", "Bullet")

    Column {
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = Color(0xFF1B263B)
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = {
                        Text(
                            title,
                            color = if (selectedTab == index)
                                Color.White
                            else
                                Color(0xFF778DA9)
                        )
                    }
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        val stats = when (selectedTab) {
            0 -> rapid
            1 -> blitz
            2 -> bullet
            else -> emptyList()
        }

        val mode = when (selectedTab) {
            0 -> "rapid"
            1 -> "blitz"
            2 -> "bullet"
            else -> "rapid"
        }

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(stats) { stat ->
                InfoCard {
                    Text(
                        text = stat.opening.name,
                        color = Color.White,
                        modifier = Modifier.clickable {
                            val encodedOpening = Uri.encode(stat.opening.displayName)
                            println(mode)
                            println(stat.opening.name)
                            navController.navigate(
                                "${Routes.OPENING_GAMES}/${tabs[selectedTab].lowercase()}/${stat.opening.name}/${nickname.lowercase()}"
                            )

                        }
                    )

                    Spacer(Modifier.height(4.dp))

                    Text(
                        "Games: ${stat.totalGamesPlayed}",
                        color = Color(0xFF778DA9),
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        "W: ${stat.totalWins}  D: ${stat.totalDraws}  L: ${stat.totalLosses}",
                        color = Color(0xFF778DA9),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}
@Composable
private fun InfoCard(content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1B263B)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(Modifier.padding(16.dp), content = content)
    }
}

@Composable
private fun LabeledText(label: String, value: String) {
    Row(Modifier.fillMaxWidth()) {
        Text("$label: ", color = Color(0xFF778DA9))
        Text(value, color = Color(0xFFE0E1DD))
    }
}

