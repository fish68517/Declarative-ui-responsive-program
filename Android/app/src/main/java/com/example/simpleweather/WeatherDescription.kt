package com.example.simpleweather

import com.squareup.moshi.Json

data class WeatherDescription(
    @Json(name = "main") val main: String,
    @Json(name = "description") val description: String,
    @Json(name = "icon") val icon: String
)