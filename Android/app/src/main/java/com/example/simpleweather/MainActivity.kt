package com.example.simpleweather

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.input.ImeAction
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.simpleweather.ui.theme.SimpleWeatherTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // 使用我们App的主题
            SimpleWeatherTheme {
                // 调用我们创建的 WeatherScreen Composable
                WeatherScreen()
            }
        }
    }

    // =================================================================================
// 6. UI界面 (Composable UI) - 声明式UI组件
// =================================================================================

    @Composable
    fun WeatherScreen(viewModel: WeatherViewModel = viewModel()) {
        // 使用collectAsStateWithLifecycle(在build.gradle中添加依赖)或collectAsState来订阅StateFlow
        // 当viewModel.uiState的值变化时，这个Composable会自动重组（刷新）
        val uiState by viewModel.uiState.collectAsState()

        MaterialTheme {
            Surface(modifier = Modifier.fillMaxSize()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    SearchBar(onSearch = { city ->
                        viewModel.fetchWeather(city)
                    })

                    Spacer(modifier = Modifier.height(32.dp))

                    // 根据不同的UI状态，显示不同的界面内容
                    when (val state = uiState) {
                        is WeatherUiState.Idle -> {
                            Text("输入城市名以查询天气", style = MaterialTheme.typography.bodyLarge)
                        }
                        is WeatherUiState.Loading -> {
                            CircularProgressIndicator()
                        }
                        is WeatherUiState.Success -> {
                            WeatherInfoDisplay(weatherData = state.data)
                        }
                        is WeatherUiState.Error -> {
                            ErrorView(message = state.message)
                        }
                    }
                }
            }
        }
    }


    /**
     * SearchBar 函数: 这是一个专门用于构建搜索框 UI 的可组合函数（Composable）。
     * OutlinedTextField: 这是构成搜索框核心视觉的组件。它是一个来自 Material 3 设计库的带有轮廓边框的文本输入框。
     * 调用位置: 这个 SearchBar 函数在 WeatherScreen 函数的 Column 布局中被调用，从而显示在屏幕的上方。
     *
     *  @param onSearch 一个函数类型的参数，当用户在搜索框中输入城市名并按下搜索键时会被调用，传递用户输入的文本。
     *  @OptIn(ExperimentalMaterial3Api::class) 注解: 这个注解表示我们正在使用 Material 3 库中的实验性 API。OutlinedTextField 目前仍处于实验阶段，因此需要这个注解来避免编译警告。
     *  @Composable 注解: 这个注解表明 SearchBar 是一个可组合函数，可以在 Jetpack Compose 的 UI 树中使用。
     */

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun SearchBar(onSearch: (String) -> Unit) {
        var text by remember { mutableStateOf("") }
        val keyboardController = LocalSoftwareKeyboardController.current

        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("输入城市名，例如：北京") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = {
                onSearch(text)
                // 隐藏键盘
                keyboardController?.hide()
            })
        )
    }

    @Composable
    fun WeatherInfoDisplay(weatherData: WeatherResponse) {
        val weather = weatherData.weather.firstOrNull()
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(weatherData.name, fontSize = 32.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))

            if (weather != null) {
                AsyncImage(
                    model = "https://openweathermap.org/img/wn/${weather.icon}@4x.png",
                    contentDescription = weather.description,
                    modifier = Modifier.size(120.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(weather.description, fontSize = 20.sp)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("${weatherData.main.temp}°C", fontSize = 48.sp, fontWeight = FontWeight.Light)
        }
    }

    @Composable
    fun ErrorView(message: String) {
        Text(
            text = "查询失败: $message",
            color = Color.Red,
            textAlign = TextAlign.Center
        )
    }
}