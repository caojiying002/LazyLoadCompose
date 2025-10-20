package com.example.compose.lazyload.ui.tabs

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Tab页面用户意图
 */
sealed interface TabPageIntent {
    data object InitialLoad : TabPageIntent  // 首次加载
    data object Retry : TabPageIntent        // 失败重试
}

/**
 * Tab页面UI状态
 */
data class TabPageUiState(
    val isLoading: Boolean = false,
    val data: String = "",
    val error: String? = null
)

/**
 * Tab页面通用ViewModel
 * 处理懒加载逻辑：仅在首次可见时加载数据
 */
class TabPageViewModel(
    private val tabName: String
) : ViewModel() {

    private val _uiState = MutableStateFlow(TabPageUiState())
    val uiState: StateFlow<TabPageUiState> = _uiState.asStateFlow()

    // 标记是否已尝试加载（无论成功失败），避免重复加载
    private var hasLoadAttempted = false

    /**
     * 处理用户意图
     */
    fun processIntent(intent: TabPageIntent) {
        when (intent) {
            is TabPageIntent.InitialLoad -> handleInitialLoad()
            is TabPageIntent.Retry -> handleRetry()
        }
    }

    private fun handleInitialLoad() {
        if (!hasLoadAttempted && !_uiState.value.isLoading) {
            hasLoadAttempted = true
            loadData()
        }
    }

    private fun handleRetry() {
        // 重试逻辑：允许重新加载
        if (!_uiState.value.isLoading) {
            loadData()
        }
    }

    private fun loadData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            try {
                // 模拟网络请求
                delay(1500)
                val mockData = "[$tabName] 加载完成\n当前时间: ${System.currentTimeMillis()}"

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    data = mockData
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "加载失败"
                )
            }
        }
    }
}
