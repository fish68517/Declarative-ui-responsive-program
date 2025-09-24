package com.example.simpleweather

import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

// Retrofit单例对象，用于创建API服务实例
/**
 * 1: RetrofitClient 是一个单例（Singleton）对象。在 Kotlin 中，使用 object 关键字可以非常方便地创建一个单例，这意味着在整个应用程序中，RetrofitClient 只会存在一个实例。
 * private const val BASE_URL: 使用 const val 定义了一个编译时常量，这是定义这类常量的最佳方式
 * val instance: WeatherApiService by lazy { ... }: 这是此对象最关键的部分
 *   lazy { ... }: 这是一个延迟初始化属性，当第一次访问时才会初始化。
 *   instance: 创建一个 WeatherApiService 实例，并返回给外部调用者。
 *
 */
object RetrofitClient {
    private const val BASE_URL = "https://api.openweathermap.org/"

    val instance: WeatherApiService by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
        retrofit.create(WeatherApiService::class.java)
    }
}
