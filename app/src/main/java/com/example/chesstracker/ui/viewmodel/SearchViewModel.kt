package com.example.chesstracker.ui.viewmodel

import Opening
import android.provider.ContactsContract
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.chesstracker.data.Game
import com.example.chesstracker.data.OpeningStats
import com.example.chesstracker.data.PlayerGames
import com.example.chesstracker.data.PlayerResponse
import com.example.chesstracker.data.PlayerStats
import com.example.chesstracker.domain.PlayerRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import java.time.Month
import java.time.Year

class SearchViewModel : ViewModel(){
    private val _nickname = MutableStateFlow("ocevn")
    val nickname: MutableStateFlow<String> = _nickname
    private val _player = MutableStateFlow<PlayerResponse?>(null)
    val player: MutableStateFlow<PlayerResponse?> = _player
    private val _isLoading = MutableStateFlow(false)
    val isLoading: MutableStateFlow<Boolean> = _isLoading
    private val _playerRating = MutableStateFlow<PlayerStats?>(null)
    val playerRating: StateFlow<PlayerStats?> = _playerRating
    private val _playerGames = MutableStateFlow<List<Game>>(emptyList())
    val playerGames: StateFlow<List<Game>> = _playerGames

    private val _openingStatsRapid = MutableStateFlow<List<OpeningStats>>(emptyList())
    val openingStatsRapid: StateFlow<List<OpeningStats>> = _openingStatsRapid
    private val _openingStatsBlitz = MutableStateFlow<List<OpeningStats>>(emptyList())
    val openingStatsBlitz: StateFlow<List<OpeningStats>> = _openingStatsBlitz

    private val _openingStatsBullet = MutableStateFlow<List<OpeningStats>>(emptyList())
    val openingStatsBullet: StateFlow<List<OpeningStats>> = _openingStatsBullet


    fun search(nickname: String){
        viewModelScope.launch {
            try {
                _player.value = PlayerRepository.search(nickname)
                _playerRating.value = PlayerRepository.stats(nickname)
                val list = mutableListOf<Game>()
                PlayerRepository.playerArchives(nickname)?.take(3)
                    ?.forEach { ym ->
                        println(ym)
                        list.addAll(PlayerRepository.playerGames(nickname, ym.year, ym.month)?.games?.reversed()
                        ?: listOf())
                    }
                _playerGames.value = list
                _openingStatsRapid.value = formStats(nickname,list,"rapid")
                _openingStatsBlitz.value = formStats(nickname,list,"blitz")
                _openingStatsBullet.value = formStats(nickname,list,"bullet")
                println("dsada" + _playerGames.value.take(2))
                _isLoading.value = false
            } catch (e: Exception){
                println(e.stackTrace)
                _isLoading.value = true
            }
            }
        }
    fun updateNickname(value: String) {
        _nickname.value = value
        println(_nickname.value)
    }
    private fun formStats(username:String,games: List<Game>, mode: String): List<OpeningStats> {
        return games
            .filter { it.gambit != null }
            .filter { it.timeClass == mode }
            .groupBy { it.gambit!! }
            .map { (opening, gamesForOpening) ->
                val wins = gamesForOpening.count {
                    it.playerResult(username) == "W"
                }

                val losses = gamesForOpening.count {
                    it.playerResult(username) == "L"
                }

                val draws = gamesForOpening.count {
                    it.playerResult(username) == "D"
                }

                OpeningStats(
                    opening = opening,
                    totalGamesPlayed = gamesForOpening.size,
                    totalWins = wins,
                    totalLosses = losses,
                    totalDraws = draws
                )
            }
            .sortedByDescending { it.totalGamesPlayed }
    }
    private fun Game.playerResult(username: String): String {
        return when {
            white.username.equals(username, ignoreCase = true) -> white.result
            black.username.equals(username, ignoreCase = true) -> black.result
            else -> error("User not found in game")
        }
    }
    fun specificGames(mode: String, openingName: String) : List<Game>{
        return _playerGames.value
            .filter { it.timeClass.equals(mode, ignoreCase = true) }
            .filter {
                println(it.gambit?.name+"asdasd")
                it.gambit?.name.equals(openingName, ignoreCase = true) }
    }
}