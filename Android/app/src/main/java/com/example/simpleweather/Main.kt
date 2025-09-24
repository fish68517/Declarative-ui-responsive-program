package com.example.simpleweather

import com.squareup.moshi.Json

data class Main(
    @Json(name = "temp") val temp: Double
)