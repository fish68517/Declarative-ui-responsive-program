package com.example.simpleweather

/**
 * 天气 UI 状态
 *    好的，我们来分析 `WeatherUiState` 的语法特征。
 *
 * 这是一个 `sealed interface`（密封接口），是 Kotlin 中一个非常强大的特性，特别适用于定义一组有限的状态或类型。
 *
 * ### 语法特征
 *
 * 1.  **`sealed interface`**:
 *     *   **密封性**: `sealed` 关键字意味着这个接口的所有直接实现都必须在同一个文件中声明。在这个例子中，`Idle`, `Loading`, `Success`, 和 `Error` 就是 `WeatherUiState` 的所有可能实现。
 *     *   **编译时检查**: 这种限制使得编译器能够知道所有可能的子类型。当你使用 `when` 表达式来处理一个 `WeatherUiState` 类型的变量时，编译器可以检查你是否处理了所有可能的情况。如果你遗漏了任何一个状态，编译器会报错，这极大地增强了代码的健壮性，防止了因忘记处理某个状态而导致的运行时错误。
 *
 * 2.  **`data object`**:
 *     *   `Idle` 和 `Loading` 被声明为 `data object`。这是一个 Kotlin 1.9 引入的特性。
 *     *   它结合了 `data class` 和 `object` 的优点。它是一个单例（`object`），表示这个状态在整个应用中只有一个实例，因为像“空闲”或“加载中”这样的状态本身不需要携带任何数据，也无需创建多个实例。
 *     *   同时，它也拥有 `data` 类的特性，比如提供一个更具可读性的 `toString()` 实现，这在调试时很有用。对于无参数的状态，`data object` 是比 `data class` 更高效和语义更清晰的选择。
 *
 * 3.  **`data class`**:
 *     *   `Success` 和 `Error` 被声明为 `data class`。
 *     *   这是因为这些状态需要携带额外的数据。`Success` 状态需要包含成功获取的 `WeatherResponse` 数据，而 `Error` 状态需要包含具体的错误信息 `message`。
 *     *   `data class` 会自动为这些数据生成 `equals()`, `hashCode()`, `toString()` 等实用方法。
 *
 * ### 总结
 *
 * `WeatherUiState` 的语法是完全正确的，并且采用了现代 Kotlin 的最佳实践来对 UI 状态进行建模。
 *
 * *   它通过 `sealed interface` 创建了一个类型安全、封闭的状态机。
 * *   它巧妙地使用 `data object` 来表示无数据的单例状态，并使用 `data class` 来表示携带数据的状态。
 *
 * 这种模式使得在 ViewModel 和 UI 层处理不同的界面状态（如显示加载指示器、显示数据或显示错误信息）变得非常清晰、安全和易于维护。
 */
sealed interface WeatherUiState {
    data object Idle : WeatherUiState // 初始/空闲状态
    data object Loading : WeatherUiState // 加载中状态
    data class Success(val data: WeatherResponse) : WeatherUiState // 成功状态
    data class Error(val message: String) : WeatherUiState // 错误状态
}