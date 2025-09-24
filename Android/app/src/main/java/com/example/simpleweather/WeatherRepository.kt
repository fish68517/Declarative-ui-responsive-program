package com.example.simpleweather

import okio.IOException

class WeatherRepository {
    private val apiService = RetrofitClient.instance
    // TODO: 在这里替换为你的OpenWeatherMap API Key
    private val apiKey = "YOUR_API_KEY_HERE"

    /**
     * 获取天气信息
     *  suspend 函数，表示这是一个可以挂起的函数，通常用于协程中进行异步操作。
     * @param city 城市名称
     * @return Result<WeatherResponse>
     */
    suspend fun getWeather(city: String): Result<WeatherResponse> {
        return try {
            val response = apiService.getWeather(city, apiKey)
            Result.success(response)
        } catch (e: IOException) {
            Result.failure(e)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}