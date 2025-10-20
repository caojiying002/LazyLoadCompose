package com.example.compose.lazyload.ui.main

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * 主页面用户意图
 */
sealed interface MainIntent {
    data class SwitchTab(val tabIndex: Int) : MainIntent
}

/**
 * 主页面UI状态
 */
data class MainUiState(
    val currentTabIndex: Int = 0
)

/**
 * 主页面ViewModel
 * 管理底部Tab的切换状态
 */
class MainViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    /**
     * 处理用户意图
     */
    fun processIntent(intent: MainIntent) {
        when (intent) {
            is MainIntent.SwitchTab -> handleSwitchTab(intent.tabIndex)
        }
    }

    private fun handleSwitchTab(tabIndex: Int) {
        _uiState.value = _uiState.value.copy(currentTabIndex = tabIndex)
    }
}
