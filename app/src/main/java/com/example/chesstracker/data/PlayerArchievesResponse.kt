package com.example.chesstracker.data

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class PlayerArchivesResponse(
    @Json(name = "archives")
    val archives: List<String>
)