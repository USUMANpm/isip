package com.focusbuddy.app.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.focusbuddy.app.ui.components.CardSurface
import com.focusbuddy.app.ui.theme.*

/**
 * 2️⃣ ЭКРАН СТАТИСТИКИ
 * Метрики, недельный график, достижения и календарь продуктивности.
 */
@Composable
fun StatsScreen(contentModifier: Modifier = Modifier) {
    Column(
        modifier = contentModifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
    ) {
        Spacer(Modifier.height(12.dp))
        Text(
            "Статистика",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(16.dp))

        // ── Карточки метрик ──
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MetricCard("🔥", "7 дней", "Серия подряд", FocusBlue, Modifier.weight(1f))
            MetricCard("⏱", "12ч 45м", "Всего фокуса", Violet, Modifier.weight(1f))
            MetricCard("🍅", "24", "Сессии", Teal, Modifier.weight(1f))
        }

        Spacer(Modifier.height(20.dp))

        // ── Недельный график ──
        CardSurface(modifier = Modifier.fillMaxWidth()) {
            Text("Фокус-часы за неделю", fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(16.dp))
            WeeklyBarChart(
                data = listOf(
                    "Пн" to 1.5f, "Вт" to 2.5f, "Ср" to 1.0f,
                    "Чт" to 3.0f, "Пт" to 2.0f, "Сб" to 0.5f, "Вс" to 2.2f
                ),
                maxValue = 3.5f
            )
        }

        Spacer(Modifier.height(20.dp))

        // ── Достижения ──
        CardSurface(modifier = Modifier.fillMaxWidth()) {
            Text("Достижения", fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(14.dp))
            AchievementRow("🐦", "Early Bird", "Сессии до 8:00 утра", Amber)
            Spacer(Modifier.height(10.dp))
            AchievementRow("🧠", "Deep Work", "Пять сессий 50/10", FocusBlue)
            Spacer(Modifier.height(10.dp))
            AchievementRow("🏆", "Focus Master", "Серия 7+ дней", Teal)
        }

        Spacer(Modifier.height(20.dp))

        // ── Календарь продуктивности ──
        CardSurface(modifier = Modifier.fillMaxWidth()) {
            Text("Ноябрь 2026", fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            ProductivityCalendar(
                productiveDays = setOf(2, 3, 5, 6, 9, 10, 11, 13, 16, 17, 19, 20, 23, 24, 26, 27),
                today = 2
            )
        }

        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun MetricCard(
    emoji: String, value: String, label: String,
    color: Color, modifier: Modifier = Modifier
) {
    CardSurface(modifier = modifier, contentPadding = PaddingValues(14.dp)) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .background(color.copy(alpha = 0.15f), RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) { Text(emoji, fontSize = 18.sp) }
        Spacer(Modifier.height(10.dp))
        Text(value, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = color)
        Text(
            label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun WeeklyBarChart(data: List<Pair<String, Float>>, maxValue: Float) {
    Column {
        Canvas(modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)) {
            val n = data.size
            val slot = size.width / n
            val barW = slot * 0.45f
            data.forEachIndexed { i, (_, v) ->
                val h = (v / maxValue) * size.height
                val left = i * slot + (slot - barW) / 2
                drawRoundRect(
                    brush = if (i == 3) Brush.verticalGradient(listOf(FocusBlue, FocusBlueDark))
                    else Brush.verticalGradient(listOf(FocusBlueLight, FocusBlue.copy(alpha = 0.7f))),
                    topLeft = Offset(left, size.height - h),
                    size = Size(barW, h),
                    cornerRadius = CornerRadius(barW / 2, barW / 2)
                )
            }
        }
        Spacer(Modifier.height(6.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            data.forEach { (day, _) ->
                Text(
                    day,
                    modifier = Modifier.weight(1f),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun AchievementRow(emoji: String, title: String, desc: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(46.dp)
                .background(color.copy(alpha = 0.15f), CircleShape),
            contentAlignment = Alignment.Center
        ) { Text(emoji, fontSize = 20.sp) }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.SemiBold)
            Text(
                desc,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Icon(Icons.Filled.CheckCircle, null, tint = color, modifier = Modifier.size(22.dp))
    }
}

@Composable
private fun ProductivityCalendar(productiveDays: Set<Int>, today: Int) {
    val weekLabels = listOf("Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс")
    // Ноябрь 2026 начинается с воскресенья → смещение 6
    val firstDayOffset = 6
    val daysInMonth = 30

    Row(modifier = Modifier.fillMaxWidth()) {
        weekLabels.forEach {
            Text(
                it, modifier = Modifier.weight(1f),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
    Spacer(Modifier.height(8.dp))

    val cells = firstDayOffset + daysInMonth
    val rows = (cells + 6) / 7
    for (r in 0 until rows) {
        Row(modifier = Modifier.fillMaxWidth()) {
            for (c in 0 until 7) {
                val idx = r * 7 + c
                val day = idx - firstDayOffset + 1
                Box(
                    modifier = Modifier.weight(1f).height(34.dp),
                    contentAlignment = Alignment.Center
                ) {
                    if (day in 1..daysInMonth) {
                        val isProductive = day in productiveDays
                        val isToday = day == today
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .background(
                                    when {
                                        isToday -> FocusBlue
                                        isProductive -> FocusBlueLight
                                        else -> Color.Transparent
                                    },
                                    CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "$day",
                                fontSize = 12.sp,
                                fontWeight = if (isToday) FontWeight.Bold else FontWeight.Normal,
                                color = when {
                                    isToday -> Color.White
                                    isProductive -> FocusBlueDark
                                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
