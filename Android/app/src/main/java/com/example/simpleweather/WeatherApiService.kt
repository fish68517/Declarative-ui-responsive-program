package com.example.simpleweather

import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApiService {

    @GET("data/2.5/weather")
    /**
     * 它是一个 suspend 函数，这意味着它被设计为在 Kotlin 协程中异步执行，不会阻塞主线程
     * 函数执行成功后，Retrofit 会将服务器返回的 JSON 数据自动解析成一个 WeatherResponse 对象。
     */
    suspend fun getWeather(
        @Query("q") cityName: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric", // 使用摄氏度
        @Query("lang") lang: String = "zh_cn" // 获取中文天气描述
    ): WeatherResponse
}