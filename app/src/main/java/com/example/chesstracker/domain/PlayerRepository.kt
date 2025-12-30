package com.example.chesstracker.domain

import android.provider.ContactsContract
import com.example.chesstracker.data.PlayerGames
import com.example.chesstracker.data.PlayerResponse
import com.example.chesstracker.data.PlayerStats
import com.example.chesstracker.data.YearMonth
import com.example.chesstracker.domain.APIService.ChessComApiService
import com.google.gson.GsonBuilder
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.converter.gson.GsonConverterFactory
import okhttp3.logging.HttpLoggingInterceptor

import retrofit2.converter.moshi.MoshiConverterFactory

object PlayerRepository {
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
    private val gson = GsonBuilder()
        .setDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
        .create()
    private val okHttpClient =  OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    val retrofit = Retrofit.Builder()
        .baseUrl("https://api.chess.com/")
        .client(okHttpClient)
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()
    private val api = retrofit.create(ChessComApiService::class.java)

    suspend fun search(nickname: String) : PlayerResponse? {
        println("🔍 [Repository] Starting search for nickname='$nickname'")
        try {
            val response = api.getPlayer(nickname)
            if(response.isSuccessful){
                val body = response.body()
                println("$body")
                return body
            } else{
                println("❌ [Repository] Request FAILED with code ${response.code()}")
                println("❌ [Repository] Error body: ${response.errorBody()?.string()}")
                null
            }
        } catch (e: Exception){
            println("💥 [Repository] Exception thrown during search: ${e.message}")
            e.printStackTrace()
            null
        }
        return null;
    }
    suspend fun stats(nickname: String) : PlayerStats? {
        try {
            val response = api.getPlayersStats(nickname)
            if(response.isSuccessful){
                val body = response.body()
                println("$body")
                return PlayerStats(
                    body?.blitz?.last?.rating ?: 0, body?.rapid?.last?.rating ?: 0,
                    body?.bullet?.last?.rating ?: 0)
            } else{
                println("❌ [Repository] Request FAILED with code ${response.code()}")
                println("❌ [Repository] Error body: ${response.errorBody()?.string()}")
                null
            }
        } catch (e: Exception){
            println("💥 [Repository] Exception thrown during search: ${e.message}")
            e.printStackTrace()
            null
        }
        return null;
    }
    suspend fun playerGames(nickname: String, year: Int, month: String): PlayerGames?{
        try {
            val response = api.getPlayerGames(nickname,year,month)
            if(response.isSuccessful){
                val body = response.body()
                body?.games?.forEach { game ->
                    game.gambit = Opening.detect(firstMoves(extractMoves(game.pgn)))
                    game.white.result = determineResult(game.white.result)
                    game.black.result = determineResult(game.black.result)
                }
                return body
            } else{
                println("❌ [Repository] Request FAILED with code ${response.code()}")
                println("❌ [Repository] Error body: ${response.errorBody()?.string()}")
                null
            }
        } catch (e: Exception){
            println("💥 [Repository] Exception thrown during search: ${e.message}")
            e.printStackTrace()
            null
        }
        return null;
    }
    suspend fun playerArchives(nickname: String): List<YearMonth>?{
        try {
            val response = api.getPlayersArchives(nickname)
            if(response.isSuccessful){
                val body = response.body()
                println("$body")
                val list = mutableListOf<YearMonth>()
                return body?.archives
                    ?.map(::toYearMonth)
                    ?.reversed()
            } else{
                println("❌ [Repository] Request FAILED with code ${response.code()}")
                println("❌ [Repository] Error body: ${response.errorBody()?.string()}")
                null
            }
        } catch (e: Exception){
            println("💥 [Repository] Exception thrown during search: ${e.message}")
            e.printStackTrace()
            null
        }
        return null;
    }
    private fun toYearMonth(string: String) : YearMonth{
        val segments = string.trimEnd('/').split("/")
        val year = segments[segments.size - 2].toInt()
        val month = segments.last()
        return YearMonth(year, month)
    }
    private fun determineResult(result: String ) : String {
        return when (result.lowercase()) {
            "win" -> "W"
            "stalemate", "agreed", "repetition", "insufficient" -> "D"
            else -> "L"
        }
    }

}