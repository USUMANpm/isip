package com.focusbuddy.app.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.focusbuddy.app.ui.components.CardSurface
import com.focusbuddy.app.ui.components.ChipBadge
import com.focusbuddy.app.ui.theme.FocusBlue
import com.focusbuddy.app.ui.theme.FocusBlueDark
import com.focusbuddy.app.ui.theme.FocusBlueLight
import com.focusbuddy.app.ui.theme.Amber
import kotlinx.coroutines.delay

/**
 * 1️⃣ ГЛАВНЫЙ ЭКРАН — ТАЙМЕР ФОКУСИРОВКИ
 * Круговой Pomodoro-таймер на 25 минут, текущая задача,
 * блок Today's Progress и кнопка Start Session.
 */
@Composable
fun TimerScreen(contentModifier: Modifier = Modifier) {
    val totalSeconds = remember { mutableStateOf(25 * 60) }
    val remainingSeconds = remember { mutableStateOf(25 * 60) }
    var running by remember { mutableStateOf(false) }
    var isBreak by remember { mutableStateOf(false) }

    // Тик таймера
    LaunchedEffect(running) {
        while (running && remainingSeconds.value > 0) {
            delay(1000L)
            remainingSeconds.value -= 1
        }
        if (remainingSeconds.value == 0) running = false
    }

    val progress = if (totalSeconds.value == 0) 0f
    else 1f - remainingSeconds.value.toFloat() / totalSeconds.value.toFloat()
    val animProgress by animateFloatAsState(targetValue = progress, label = "timer")

    Column(
        modifier = contentModifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(12.dp))

        // ── Верхняя панель ──
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "FocusBuddy",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            ChipBadge(
                text = if (isBreak) "☕ Перерыв" else "🍅 Pomodoro",
                color = if (isBreak) Amber else FocusBlue,
                textColor = if (isBreak) Amber else FocusBlueDark
            )
        }

        Spacer(Modifier.height(20.dp))

        // ── Текущая учебная задача ──
        CardSurface(modifier = Modifier.fillMaxWidth()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(FocusBlueLight, RoundedCornerShape(14.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Bolt, null, tint = FocusBlueDark)
                }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        "Текущая задача",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        "Математика — Глава 5",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        Spacer(Modifier.height(28.dp))

        // ── Круговой таймер ──
        val mm = remainingSeconds.value / 60
        val ss = remainingSeconds.value % 60
        Box(contentAlignment = Alignment.Center) {
            Canvas(modifier = Modifier.size(260.dp)) {
                val stroke = Stroke(width = 18.dp.toPx(), cap = StrokeCap.Round)
                val inset = 9.dp.toPx()
                val arcSize = Size(size.width - inset * 2, size.height - inset * 2)
                val topLeft = Offset(inset, inset)

                // Фоновое кольцо
                drawArc(
                    color = FocusBlueLight.copy(alpha = 0.6f),
                    startAngle = -90f, sweepAngle = 360f,
                    useCenter = false, topLeft = topLeft, size = arcSize, style = stroke
                )
                // Прогресс
                drawArc(
                    brush = Brush.sweepGradient(listOf(Color(0xFF9CC0FF), FocusBlue, FocusBlueDark)),
                    startAngle = -90f,
                    sweepAngle = 360f * animProgress,
                    useCenter = false, topLeft = topLeft, size = arcSize, style = stroke
                )
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "%02d:%02d".format(mm, ss),
                    fontSize = 56.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    if (running) "Фокусируйся! 🎯" else "Готов к сессии?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(Modifier.height(28.dp))

        // ── Кнопка Start Session ──
        Button(
            onClick = { running = !running },
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(containerColor = FocusBlue)
        ) {
            Icon(Icons.Filled.PlayArrow, null)
            Spacer(Modifier.width(8.dp))
            Text(
                if (running) "Пауза" else "Start Session",
                fontSize = 17.sp, fontWeight = FontWeight.SemiBold
            )
        }
        TextButton(onClick = {
            running = false
            isBreak = !isBreak
            totalSeconds.value = if (isBreak) 5 * 60 else 25 * 60
            remainingSeconds.value = totalSeconds.value
        }) {
            Text(if (isBreak) "Вернуться к фокусу (25:00)" else "Режим перерыва (05:00)",
                color = FocusBlueDark)
        }

        Spacer(Modifier.height(12.dp))

        // ── Today's Progress ──
        CardSurface(modifier = Modifier.fillMaxWidth()) {
            Text(
                "Today's Progress",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(14.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                ProgressStat("3", "Сессии", FocusBlue, Modifier.weight(1f))
                ProgressStat("1ч 15м", "Фокус", FocusBlueDark, Modifier.weight(1f))
                ProgressStat("7 🔥", "Серия дней", Amber, Modifier.weight(1f))
            }
        }

        Spacer(Modifier.height(20.dp))
    }
}

@Composable
private fun ProgressStat(value: String, label: String, color: Color, modifier: Modifier = Modifier) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = color)
        Text(
            label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
