# Материалы для публикации GPS+ Tile (Google Play / RuStore)

## Основная информация
- **Application ID:** `com.bakhar.gpstoggle`
- **Версия:** `1.2` (`versionCode = 3`)
- **Целевой SDK:** Android 15 (API 35), минимальный SDK: Android 8.0 (API 26)
- **Категория:** Инструменты (Tools)
- **Файлы для загрузки:**
  - Google Play: `app/build/outputs/bundle/release/app-release.aab`
  - RuStore / GitHub: `app/build/outputs/apk/release/app-release.apk`
- **Графика:**
  - Иконка (512x512): `store/ic_play_512.png`
  - Баннер Google Play (1024x500): `store/feature_graphic_1024x500.png`

---

## Тексты для Google Play / RuStore (Русский)

### Название приложения (до 30 символов)
`GPS+ Tile`

### Краткое описание (до 80 символов - 76 символов)
`Минималистичная плитка быстрого переключения GPS в шторке без фона и Root.`

### Полное описание
`GPS+ Tile` - лёгкая и минималистичная утилита, добавляющая отдельную плитку **GPS+** в шторку быстрых настроек Android для быстрого включения и выключения системной геолокации одним нажатием.

**Основные возможности:**
- Отдельная плитка **GPS+** в шторке с собственной векторной иконкой (прицел в активном состоянии и перечёркнутый прицел в выключенном) для визуального отличия от системных плиток.
- Работа исключительно по системным событиям `TileService` - без фоновых сервисов, планировщиков, автозапуска и расхода батареи.
- Добавление плитки в шторку в одно нажатие (на Android 13 и выше) и поддержка долгого нажатия на плитку для перехода к настройкам.
- Встроенный статус прав, кнопка тестового переключения и быстрый переход к системным настройкам геолокации.
- 100% офлайн: приложение не требует доступа в интернет, не читает ваши координаты, не содержит рекламы и трекеров.

**Важно - разовая настройка (без Root):**
Для прямого переключения системного тумблера геолокации Android требует системное разрешение `WRITE_SECURE_SETTINGS`. Его нужно выдать один раз после установки через ПК (ADB) или прямо на смартфоне через Shizuku / aShell:

`adb shell pm grant com.bakhar.gpstoggle android.permission.WRITE_SECURE_SETTINGS`

Готовые команды с кнопками «Копировать» и краткая памятка для разных оболочек (Samsung, Pixel, Honor, Xiaomi/HyperOS, OPPO/Realme/OnePlus) встроены прямо на главный экран приложения. После выдачи права подключение к ПК и сторонние сервисы в фоне больше не нужны.

---

## Тексты для Google Play (English - Default)

### App Name (max 30 chars)
`GPS+ Tile`

### Short Description (max 80 chars - 77 chars)
`Minimalist Quick Settings tile to toggle system GPS with zero background use.`

### Full Description
**GPS+ Tile** is a lightweight, minimalist Android utility that adds a dedicated **GPS+** tile to your Quick Settings shade for one-tap control of the system Location switch.

**Key Features:**
- Dedicated **GPS+** Quick Settings tile with distinct custom vector icons (crosshair when enabled, crossed-out crosshair when disabled).
- Pure event-driven `TileService` architecture - no background services, no schedulers, no Root, and zero idle battery drain.
- One-tap tile installation on Android 13+ via `StatusBarManager.requestAddTileService`, plus long-press support to open app status.
- Built-in permission status indicator, test toggle button, and quick shortcut to system Location settings.
- 100% offline and private: no Internet permission, no location reading, no ads, and no analytics.

**One-Time Setup Required (No Root):**
Because Android protects system Location settings, toggling GPS directly requires granting `WRITE_SECURE_SETTINGS` once via ADB from a computer or locally via Shizuku / aShell:

`adb shell pm grant com.bakhar.gpstoggle android.permission.WRITE_SECURE_SETTINGS`

Ready-to-copy commands and device-specific tips (Samsung, Pixel, Honor, Xiaomi/HyperOS, OPPO/Realme/OnePlus) are built into the main screen. After granting the permission once, no PC connection or background helper is required.

---

## Заметки для ревьюера Google Play (App Review Notes)

Скопируйте этот текст в поле *Instructions for reviewers / App Access* в Google Play Console:

> GPS+ Tile is an advanced Quick Settings utility that toggles the system Location setting using `android.permission.WRITE_SECURE_SETTINGS`.
>
> 1. Without `WRITE_SECURE_SETTINGS`, the app clearly displays "Not granted", provides the exact one-time ADB command with a Copy button, and provides a working "Open System Location Settings" button as a fallback.
> 2. To test direct GPS toggling, grant the permission via ADB:
>    `adb shell pm grant com.bakhar.gpstoggle android.permission.WRITE_SECURE_SETTINGS`
> 3. Reopen the app: status changes to "Granted". Tap "Test: Toggle GPS" or add the "GPS+" tile to Quick Settings via "Add Tile to Quick Settings" and tap the tile to toggle Location on/off.
> 4. The app requests no Internet permission, runs no background services, and collects zero user data.

---

## Форма Data Safety (Безопасность данных) в Google Play Console

- **Собирает ли приложение или передаёт ли данные пользователей?** -> **Нет (No)**.
- Приложение не имеет разрешения `android.permission.INTERNET` и работает полностью локально.
- Ссылку на `PRIVACY_POLICY.md` опубликуйте (например, через GitHub Pages) и вставьте в раздел *Политика конфиденциальности*.
