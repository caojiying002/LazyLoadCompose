package com.example.compose.lazyload.ui.main

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsBottomHeight
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.compose.lazyload.ui.tabs.CategoryTab
import com.example.compose.lazyload.ui.tabs.DiscoverTab
import com.example.compose.lazyload.ui.tabs.HomeTab
import com.example.compose.lazyload.ui.tabs.MessageTab
import com.example.compose.lazyload.ui.tabs.ProfileTab

/**
 * 底部Tab配置
 */
data class TabItem(
    val label: String
)

private val tabItems = listOf(
    TabItem("首页"),
    TabItem("分类"),
    TabItem("发现"),
    TabItem("消息"),
    TabItem("我的")
)

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    viewModel: MainViewModel = viewModel(key = "main_screen") {
        MainViewModel()
    }
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            BottomNavigationBar(
                selectedIndex = uiState.currentTabIndex,
                onTabSelected = { index ->
                    viewModel.processIntent(MainIntent.SwitchTab(index))
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // 根据选中的Tab显示对应页面
            // 只有当前选中的Tab会进入Composition，其他Tab被移除
            // 但各Tab的ViewModel因为有固定key会被保留，切换时不会销毁
            when (uiState.currentTabIndex) {
                0 -> HomeTab()
                1 -> CategoryTab()
                2 -> DiscoverTab()
                3 -> MessageTab()
                4 -> ProfileTab()
            }
        }
    }
}

@Composable
private fun BottomNavigationBar(
    selectedIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        HorizontalDivider(color = Color.LightGray, thickness = 0.5.dp)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            tabItems.forEachIndexed { index, item ->
                BottomTabItem(
                    label = item.label,
                    selected = selectedIndex == index,
                    onClick = { onTabSelected(index) },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // 适配底部系统导航栏
        Spacer(modifier = Modifier.windowInsetsBottomHeight(WindowInsets.navigationBars))
    }
}

@Composable
private fun BottomTabItem(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
                role = Role.Tab
            ) { onClick() }
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            color = if (selected) Color.Black else Color.Gray,
            textAlign = TextAlign.Center
        )
    }
}
