package com.focusbuddy.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.focusbuddy.app.ui.components.CardSurface
import com.focusbuddy.app.ui.theme.*

/**
 * 3️⃣ ЭКРАН ЗАДАЧ
 * Приветствие, категории, список задач с приоритетами и прогрессом.
 */

private enum class Priority(val label: String, val color: Color) {
    HIGH("Высокий", PriorityHigh),
    MEDIUM("Средний", PriorityMedium),
    LOW("Низкий", PriorityLow)
}

private data class TaskItem(
    val id: Int,
    val title: String,
    val category: String,
    val priority: Priority,
    val time: String,
    val progress: Float,   // 0..1
    val done: Boolean = false
)

@Composable
fun TasksScreen(contentModifier: Modifier = Modifier) {
    val categories = listOf("Учёба", "Все", "Чтение", "Проекты")
    var selectedCategory by remember { mutableStateOf("Все") }

    val tasks = remember {
        mutableStateListOf(
            TaskItem(1, "Математика — Глава 5", "Учёба", Priority.HIGH, "25 мин × 4", 0.6f),
            TaskItem(2, "История — реферат «Реформы»", "Учёба", Priority.HIGH, "50 мин × 2", 0.3f),
            TaskItem(3, "Английский — Unit 6 слова", "Чтение", Priority.MEDIUM, "25 мин × 3", 0.8f),
            TaskItem(4, "Проект по физике: макет", "Проекты", Priority.MEDIUM, "50 мин × 5", 0.2f),
            TaskItem(5, "Программирование — задачи", "Учёба", Priority.LOW, "25 мин × 2", 1f, done = true)
        )
    }

    Column(
        modifier = contentModifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
    ) {
        Spacer(Modifier.height(12.dp))

        // ── Приветствие ──
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(
                    "Доброе утро, Алексей 👋",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Сегодня 4 задачи · 6ч 15м плана",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(FocusBlue, CircleShape),
                contentAlignment = Alignment.Center
            ) { Text("А", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp) }
        }

        Spacer(Modifier.height(18.dp))

        // ── Категории ──
        ScrollableTabRow(
            selectedTabIndex = categories.indexOf(selectedCategory).coerceAtLeast(0),
            edgePadding = 0.dp,
            containerColor = Color.Transparent,
            contentColor = FocusBlue,
            indicator = {}
        ) {
            categories.forEach { cat ->
                val sel = cat == selectedCategory
                Box(
                    modifier = Modifier
                        .padding(end = 8.dp, bottom = 4.dp)
                        .background(
                            if (sel) FocusBlue else MaterialTheme.colorScheme.surface,
                            RoundedCornerShape(50)
                        )
                        .clickable { selectedCategory = cat }
                        .padding(horizontal = 16.dp, vertical = 9.dp)
                ) {
                    Text(
                        cat,
                        fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.labelLarge,
                        color = if (sel) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Spacer(Modifier.height(14.dp))

        // ── Список задач ──
        val visible = if (selectedCategory == "Все") tasks
        else tasks.filter { it.category == selectedCategory }

        visible.forEach { task ->
            TaskCard(task, tasks) { idx ->
                tasks[idx] = tasks[idx].copy(done = !tasks[idx].done)
            }
            Spacer(Modifier.height(12.dp))
        }

        // ── Кнопка добавления ──
        OutlinedButton(
            onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.5.dp, FocusBlue.copy(alpha = 0.5f))
        ) {
            Icon(Icons.Filled.Add, null, tint = FocusBlue)
            Spacer(Modifier.width(8.dp))
            Text("Добавить новую задачу", color = FocusBlue, fontWeight = FontWeight.SemiBold)
        }

        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun TaskCard(task: TaskItem, all: List<TaskItem>, onToggle: (Int) -> Unit) {
    val index = all.indexOfFirst { it.id == task.id }
    CardSurface(modifier = Modifier.fillMaxWidth(), contentPadding = PaddingValues(14.dp)) {
        Row(verticalAlignment = Alignment.Top) {
            IconButton(
                onClick = { if (index >= 0) onToggle(index) },
                modifier = Modifier.size(32.dp),
                contentPadding = PaddingValues(2.dp)
            ) {
                Icon(
                    Icons.Filled.CheckCircle, null,
                    tint = if (task.done) PriorityLow else MaterialTheme.colorScheme.outline,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(Modifier.width(8.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    task.title,
                    fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.bodyLarge,
                    color = if (task.done)
                        MaterialTheme.colorScheme.onSurfaceVariant
                    else MaterialTheme.colorScheme.onSurface
                )
                Spacer(Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Filled.Schedule, null,
                        modifier = Modifier.size(14.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        task.time,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.width(10.dp))
                    Surface(
                        color = task.priority.color.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            task.priority.label,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = task.priority.color,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
                Spacer(Modifier.height(10.dp))
                LinearProgressIndicator(
                    progress = { task.progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = task.priority.color,
                    trackColor = FocusBlueLight.copy(alpha = 0.5f),
                    strokeCap = StrokeCap.Round
                )
            }
        }
    }
}

