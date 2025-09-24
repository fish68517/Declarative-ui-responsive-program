package com.example.simpleweather

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {
    private val repository = WeatherRepository()

    // 使用MutableStateFlow来持有UI状态，私有可变
    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Idle)
    // 对外暴露为不可变的StateFlow，UI层只能观察它
    val uiState = _uiState.asStateFlow()

    fun fetchWeather(city: String) {
        if (city.isBlank()) return

        viewModelScope.launch {
            _uiState.value = WeatherUiState.Loading // 1. 进入加载状态
            repository.getWeather(city)
                .onSuccess { weatherData ->
                    _uiState.value = WeatherUiState.Success(weatherData) // 2. 请求成功，更新为成功状态
                }
                .onFailure { error ->
                    _uiState.value = WeatherUiState.Error(error.message ?: "未知错误") // 3. 请求失败，更新为错误状态
                }
        }
    }
}