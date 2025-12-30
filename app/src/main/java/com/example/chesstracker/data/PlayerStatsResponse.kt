package com.example.chesstracker.data

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class PlayerStatsResponse(
    @Json(name = "chess_blitz")
    val blitz: RatingWrapper? = null,

    @Json(name = "chess_rapid")
    val rapid: RatingWrapper? = null,

    @Json(name = "chess_bullet")
    val bullet: RatingWrapper? = null
)
@JsonClass(generateAdapter = true)
data class RatingWrapper(
    val last: Rating? =null
)
@JsonClass(generateAdapter = true)
data class Rating(
    val rating: Int =0
)
