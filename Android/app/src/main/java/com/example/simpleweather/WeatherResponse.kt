package com.example.simpleweather

import com.squareup.moshi.Json

data class WeatherResponse (
    @Json(name = "weather") val weather: List<WeatherDescription>,
    @Json(name = "main") val main: Main,
    @Json(name = "name") val name: String
)


