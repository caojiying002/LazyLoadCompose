package com.example.compose.lazyload.ui.tabs

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CategoryTab(
    modifier: Modifier = Modifier,
    viewModel: TabPageViewModel = viewModel(key = "category_tab") {
        TabPageViewModel("分类")
    }
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // 每次进入 Composition 时都会调用，但 ViewModel 内部的 hasLoadAttempted 确保只加载一次
    LaunchedEffect(Unit) {
        viewModel.processIntent(TabPageIntent.InitialLoad)
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when {
            uiState.isLoading -> {
                CircularProgressIndicator()
            }
            uiState.error != null -> {
                Text(
                    text = "加载失败: ${uiState.error}",
                    modifier = Modifier.padding(16.dp)
                )
                // TODO: 如需添加重试按钮，调用 viewModel.processIntent(TabPageIntent.Retry)
            }
            uiState.data.isNotEmpty() -> {
                Text(
                    text = uiState.data,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}
