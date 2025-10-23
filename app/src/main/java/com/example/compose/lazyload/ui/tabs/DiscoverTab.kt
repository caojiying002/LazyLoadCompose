package com.example.compose.lazyload.ui.tabs

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compose.lazyload.ui.tabs.discover.DiscoverPage1
import com.example.compose.lazyload.ui.tabs.discover.DiscoverPage2
import com.example.compose.lazyload.ui.tabs.discover.DiscoverPage3
import com.example.compose.lazyload.ui.tabs.discover.DiscoverPage4
import kotlinx.coroutines.launch

/**
 * 发现 Tab - 包含 HorizontalPager 嵌套 4 个子页面
 * 实现双层懒加载：底部 Tab 懒加载 + Pager 子页面懒加载
 */
@Composable
fun DiscoverTab(modifier: Modifier = Modifier) {
    val pagerState = rememberPagerState(pageCount = { 4 })
    val coroutineScope = rememberCoroutineScope()

    Column(modifier = modifier.fillMaxSize()) {
        // 二级 Tab 指示器
        DiscoverTabRow(
            selectedTabIndex = pagerState.currentPage,
            onTabSelected = { index ->
                coroutineScope.launch {
                    pagerState.animateScrollToPage(index)
                }
            }
        )

        // HorizontalPager 包含 4 个子页面，每个子页面独立懒加载
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            when (page) {
                0 -> DiscoverPage1(pagerState = pagerState, pageIndex = 0)
                1 -> DiscoverPage2(pagerState = pagerState, pageIndex = 1)
                2 -> DiscoverPage3(pagerState = pagerState, pageIndex = 2)
                3 -> DiscoverPage4(pagerState = pagerState, pageIndex = 3)
            }
        }
    }
}

/**
 * 发现 Tab 的二级 Tab 指示器
 */
@Composable
private fun DiscoverTabRow(
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val tabTitles = listOf("推荐", "热门", "关注", "最新")

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White)
    ) {
        // 适配顶部系统状态栏
        Spacer(modifier = Modifier.windowInsetsTopHeight(WindowInsets.statusBars))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            tabTitles.forEachIndexed { index, title ->
                DiscoverTab(
                    title = title,
                    selected = selectedTabIndex == index,
                    onClick = { onTabSelected(index) },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        HorizontalDivider(color = Color.LightGray, thickness = 0.5.dp)
    }
}

@Composable
private fun DiscoverTab(
    title: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
                role = Role.Tab
            ) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                fontSize = 15.sp,
                color = if (selected) Color.Black else Color.Gray,
                textAlign = TextAlign.Center
            )

            // 选中指示器
            Spacer(modifier = Modifier.height(4.dp))
            if (selected) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.5f)
                        .height(2.dp)
                        .background(Color.Black)
                )
            }
        }
    }
}
