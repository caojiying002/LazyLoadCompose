package com.example.compose.lazyload.ui.pager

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
 * Pager 页面3
 * 复用 TabPageViewModel 实现懒加载
 */
@Composable
fun PagerPage3(
    pagerState: PagerState,
    pageIndex: Int,
    modifier: Modifier = Modifier,
    viewModel: TabPageViewModel = viewModel(key = "pager_page_3") {
        TabPageViewModel("页面3")
    }
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // ⭐ 关键：只有当页面稳定停留在当前位置时才触发加载
    // settledPage 表示滑动动画结束后最终停留的页面索引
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
