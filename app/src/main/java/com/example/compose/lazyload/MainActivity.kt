package com.example.compose.lazyload

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.compose.lazyload.ui.main.MainScreen
import com.example.compose.lazyload.ui.pager.PagerDemoScreen
import com.example.compose.lazyload.ui.theme.LazyLoadComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LazyLoadComposeTheme {
                PagerDemoScreen()
            }
        }
    }
}