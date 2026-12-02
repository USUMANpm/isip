# 📱 FocusBuddy — Android (Kotlin + Jetpack Compose)

Мобильное приложение для повышения концентрации внимания обучающихся.
Макеты 4 ключевых экранов реализованы на **Jetpack Compose (Material 3)**.

## Требования
- Android Studio (Giraffe или новее)
- **minSdk 30** (Android 11 «Rabbit»), compileSdk/targetSdk 34
- Kotlin 1.9.22, Compose BOM 2024.02.00, AGP 8.2.2

## Сборка
Откройте папку `FocusBuddy/` в Android Studio → Sync → Run на устройстве/эмуляторе API 30+.

## Экраны (нижняя навигация)
| # | Экран | Код | Содержимое |
|---|-------|-----|------------|
| 1️⃣ | Таймер фокусировки | `ui/screens/TimerScreen.kt` | Круговой Pomodoro-таймер 25:00 (Canvas + анимация), текущая задача «Математика — Глава 5», блок Today's Progress (сессии / время / серия 🔥), кнопка Start Session, режим перерыва 05:00 |
| 2️⃣ | Задачи | `ui/screens/TasksScreen.kt` | Приветствие «Доброе утро, Алексей 👋», категории (Учёба/Все/Чтение/Проекты), задачи с приоритетами (Высокий/Средний/Низкий), временем и прогресс-барами, кнопка «Добавить новую задачу» |
| 3️⃣ | Статистика | `ui/screens/StatsScreen.kt` | Метрики (серия 7 дней, 12ч 45м, 24 сессии), недельный столбчатый график фокус-часов, достижения Early Bird / Deep Work / Focus Master, календарь продуктивности |
| 4️⃣ | Настройки | `ui/screens/SettingsScreen.kt` | Режимы Pomodoro (25/5) / Deep Focus (50/10) / Custom, фоновые звуки (дождь, лес, тишина, кафе), блокировка Instagram/TikTok/Twitter/YouTube/Reddit, уведомления, тёмная тема и акцентный цвет |

## Дизайн-система (`ui/theme/Theme.kt`)
- Основной цвет: мягкий синий **#7BA7FF**
- Фон: белый / светло-голубой **#F2F6FF**
- Стиль: минимализм, скруглённые карточки (20 dp), мягкие тени
- Шрифт: системный sans-serif (по умолчанию Compose)

## Структура
```
app/src/main/java/com/focusbuddy/app/
├── MainActivity.kt            # Scaffold + нижняя навигация между экранами
└── ui/
    ├── theme/Theme.kt         # Цвета, светлая/тёмная ColorScheme
    ├── components/Common.kt   # CardSurface, ChipBadge, BottomNavBar
    └── screens/               # TimerScreen / TasksScreen / StatsScreen / SettingsScreen
```

## Интерактивность макетов
- Таймер реально отсчитывает 25:00 (пауза/старт, переключение на перерыв 5:00)
- Переключение вкладок навигации, категорий задач, отметка выполнения
- Выбор режима фокуса, звука, тумблеры блокировки приложений и темы
