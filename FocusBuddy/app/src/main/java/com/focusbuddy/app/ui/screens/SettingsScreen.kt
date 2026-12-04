package com.focusbuddy.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.focusbuddy.app.ui.components.CardSurface
import com.focusbuddy.app.ui.theme.*

/**
 * 4️⃣ ЭКРАН НАСТРОЕК
 * Режимы фокусировки, фоновые звуки, блокировка приложений,
 * уведомления, тёмная тема и акцентный цвет.
 */
@Composable
fun SettingsScreen(contentModifier: Modifier = Modifier) {
    var focusMode by remember { mutableStateOf("pomodoro") }
    var sound by remember { mutableStateOf("rain") }
    var darkTheme by remember { mutableStateOf(false) }
    var accent by remember { mutableStateOf(FocusBlue) }

    val appBlock = remember {
        mutableStateMapOf(
            "📸 Instagram" to true,
            "🎵 TikTok" to true,
            "🐦 Twitter" to false,
            "▶️ YouTube" to true,
            "👽 Reddit" to false
        )
    }

    Column(
        modifier = contentModifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
    ) {
        Spacer(Modifier.height(12.dp))
        Text(
            "Настройки",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(16.dp))

        // ── Режимы фокусировки ──
        SectionTitle("Режимы фокусировки")
        CardSurface(modifier = Modifier.fillMaxWidth()) {
            FocusModeRow("🍅", "Pomodoro", "25 мин работа / 5 мин отдых", "pomodoro", focusMode) { focusMode = it }
            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
            FocusModeRow("🧘", "Deep Focus", "50 мин работа / 10 мин отдых", "deep", focusMode) { focusMode = it }
            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
            FocusModeRow("⚙️", "Custom", "Свои интервалы", "custom", focusMode) { focusMode = it }
        }

        Spacer(Modifier.height(20.dp))

        // ── Фоновые звуки ──
        SectionTitle("Фоновые звуки")
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            SoundTile("🌧", "Дождь", "rain", sound) { sound = it }
            SoundTile("🌲", "Лес", "forest", sound) { sound = it }
            SoundTile("🤫", "Тишина", "silence", sound) { sound = it }
            SoundTile("☕", "Кафе", "cafe", sound) { sound = it }
        }

        Spacer(Modifier.height(20.dp))

        // ── Блокировка приложений ──
        SectionTitle("Блокировка приложений во время фокуса")
        CardSurface(modifier = Modifier.fillMaxWidth()) {
            appBlock.entries.forEachIndexed { i, (name, enabled) ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .then(if (i < appBlock.size - 1) Modifier.padding(bottom = 6.dp) else Modifier)
                ) {
                    Text(name, modifier = Modifier.weight(1f))
                    Switch(
                        checked = enabled,
                        onCheckedChange = { appBlock[name] = it },
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = FocusBlue,
                            checkedThumbColor = Color.White
                        )
                    )
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        // ── Уведомления ──
        SectionTitle("Уведомления")
        CardSurface(modifier = Modifier.fillMaxWidth(), contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp)) {
            SwitchRow(Icons.Filled.Notifications, "Напоминание о сессиях", "каждые 25 минут", true)
            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
            SwitchRow(Icons.Filled.Check, "Ежедневная сводка", "в 20:00", true)
            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
            SwitchRow(Icons.Filled.Notifications, "Motivационные цитаты", "утром", false)
        }

        Spacer(Modifier.height(20.dp))

        // ── Внешний вид ──
        SectionTitle("Внешний вид")
        CardSurface(modifier = Modifier.fillMaxWidth()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("🌙 Тёмная тема", modifier = Modifier.weight(1f), fontWeight = FontWeight.Medium)
                Switch(
                    checked = darkTheme,
                    onCheckedChange = { darkTheme = it },
                    colors = SwitchDefaults.colors(
                        checkedTrackColor = FocusBlue,
                        checkedThumbColor = Color.White
                    )
                )
            }
            Spacer(Modifier.height(14.dp))
            Text("Акцентный цвет", style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                listOf(FocusBlue, Violet, Teal, PriorityLow, Amber).forEach { c ->
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .background(c, CircleShape)
                            .border(
                                width = if (accent == c) 3.dp else 0.dp,
                                color = MaterialTheme.colorScheme.onSurface,
                                shape = CircleShape
                            )
                            .clickable { accent = c },
                        contentAlignment = Alignment.Center
                    ) {
                        if (accent == c) Icon(Icons.Filled.Check, null, tint = Color.White, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }

        Spacer(Modifier.height(28.dp))
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 10.dp)
    )
}

@Composable
private fun FocusModeRow(
    emoji: String, title: String, subtitle: String,
    id: String, selected: String, onSelect: (String) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect(id) }
            .padding(vertical = 10.dp)
    ) {
        Text(emoji, fontSize = 22.sp)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.SemiBold)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        RadioButton(
            selected = selected == id,
            onClick = { onSelect(id) },
            colors = RadioButtonDefaults.colors(selectedColor = FocusBlue)
        )
    }
}

@Composable
private fun SoundTile(emoji: String, label: String, id: String, selected: String, onSelect: (String) -> Unit) {
    val sel = selected == id
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .weight(1f)
            .background(
                if (sel) Brush.verticalGradient(listOf(FocusBlueLight, Color.Transparent))
                else Brush.linearGradient(listOf(MaterialTheme.colorScheme.surface, MaterialTheme.colorScheme.surface)),
                RoundedCornerShape(16.dp)
            )
            .border(
                width = if (sel) 1.5.dp else 0.dp,
                color = if (sel) FocusBlue else Color.Transparent,
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onSelect(id) }
            .padding(vertical = 12.dp, horizontal = 4.dp)
    ) {
        Text(emoji, fontSize = 24.sp)
        Spacer(Modifier.height(6.dp))
        Text(
            label,
            style = MaterialTheme.typography.labelMedium,
            color = if (sel) FocusBlueDark else MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = if (sel) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
private fun SwitchRow(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String, def: Boolean) {
    var checked by remember { mutableStateOf(def) }
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 10.dp)) {
        Icon(icon, null, tint = FocusBlue, modifier = Modifier.size(22.dp))
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.Medium)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Switch(
            checked = checked,
            onCheckedChange = { checked = it },
            colors = SwitchDefaults.colors(checkedTrackColor = FocusBlue, checkedThumbColor = Color.White)
        )
    }
}
