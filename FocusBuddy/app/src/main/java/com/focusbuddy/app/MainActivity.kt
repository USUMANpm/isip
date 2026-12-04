package com.focusbuddy.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.focusbuddy.app.ui.components.BottomNavBar
import com.focusbuddy.app.ui.screens.SettingsScreen
import com.focusbuddy.app.ui.screens.StatsScreen
import com.focusbuddy.app.ui.screens.TasksScreen
import com.focusbuddy.app.ui.screens.TimerScreen
import com.focusbuddy.app.ui.theme.FocusBuddyTheme

/**
 * MainActivity — оболочка макетов FocusBuddy.
 * Нижняя навигация переключает 4 ключевых экрана:
 * 1️⃣ Таймер  2️⃣ Задачи  3️⃣ Статистика  4️⃣ Настройки
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FocusBuddyTheme {
                var selected by remember { mutableStateOf(0) }
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background,
                    bottomBar = { BottomNavBar(selected) { selected = it } }
                ) { innerPadding ->
                    val content = Modifier.padding(innerPadding)
                    when (selected) {
                        0 -> TimerScreen(content)
                        1 -> TasksScreen(content)
                        2 -> StatsScreen(content)
                        else -> SettingsScreen(content)
                    }
                }
            }
        }
    }
}
