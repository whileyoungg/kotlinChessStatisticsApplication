package com.example.chesstracker.data

import com.squareup.moshi.Json
data class PlayerResponse(
    @Json(name = "player_id")
    val playerId: Long,
    @Json(name = "@id")
    val id: String?,
    val url: String,
    val username: String,
    val followers: Int,
    val country: String,
    @Json(name = "last_online")
    val lastOnline: Long,
    val joined: Long,
    val status: String,
    @Json(name = "is_streamer")
    val isStreamer: Boolean,
    val verified: Boolean,
    val league: String?,
    @Json(name = "streaming_platforms") val streamingPlatforms: List<StreamingPlatform>
)

data class StreamingPlatform(
    val type: String,
    @Json(name = "channel_url") val channelUrl: String
)