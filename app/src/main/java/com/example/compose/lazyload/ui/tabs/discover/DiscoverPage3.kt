package com.example.compose.lazyload.ui.tabs.discover

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.PagerState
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
import com.example.compose.lazyload.ui.tabs.TabPageIntent
import com.example.compose.lazyload.ui.tabs.TabPageViewModel

/**
 * 发现页面 - 关注
 * 复用 TabPageViewModel 实现懒加载
 */
@Composable
fun DiscoverPage3(
    pagerState: PagerState,
    pageIndex: Int,
    modifier: Modifier = Modifier,
    viewModel: TabPageViewModel = viewModel(key = "discover_page_3") {
        TabPageViewModel("发现-关注")
    }
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // 只有当页面稳定停留在当前位置时才触发加载
    LaunchedEffect(pagerState.settledPage) {
        if (pagerState.settledPage == pageIndex) {
            viewModel.processIntent(TabPageIntent.InitialLoad)
        }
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
