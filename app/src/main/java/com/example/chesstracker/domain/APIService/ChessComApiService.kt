package com.example.chesstracker.domain.APIService

import com.example.chesstracker.data.Game
import com.example.chesstracker.data.PlayerArchivesResponse
import com.example.chesstracker.data.PlayerGames
import com.example.chesstracker.data.PlayerResponse
import com.example.chesstracker.data.PlayerStats
import com.example.chesstracker.data.PlayerStatsResponse
import kotlinx.serialization.json.Json
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ChessComApiService {

        @GET("pub/player/{username}")
        suspend fun getPlayer(@Path("username") username: String): Response<PlayerResponse>
        @GET("pub/player/{username}/stats")
        suspend fun getPlayersStats(@Path("username") username: String): Response<PlayerStatsResponse>
        @GET("pub/player/{username}/games/archives")
        suspend fun getPlayersArchives(@Path("username") username: String): Response<PlayerArchivesResponse>
        @GET("pub/player/{username}/games/{YYYY}/{MM}")
        suspend fun getPlayerGames(@Path("username") username: String, @Path("YYYY") year: Int, @Path("MM") month: String): Response<PlayerGames>
}
