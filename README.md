# GPS+ Tile

Минималистичное офлайн Android-приложение (Kotlin, `minSdk 26`, `targetSdk 35`, размер релизного APK - ~36 КБ) с отдельной плиткой **GPS+** в шторке быстрых настроек для быстрого переключения системной геолокации.

Работает **без Root**, **без Shizuku в фоне**, **без Foreground Service** и **без фоновых планировщиков** - только по системным событиям `TileService`.

> Minimalist offline Android Quick Settings tile (`GPS+`) to toggle system Location using `WRITE_SECURE_SETTINGS`. Zero background services, no Root, ~36 KB release APK.

---

## Скриншоты

<p align="left">
  <img src="docs/screenshots/01_main_top.png" width="260" alt="Главный экран GPS+ Tile" />
  <img src="docs/screenshots/02_main_bottom.png" width="260" alt="Инструкция и особенности прошивок" />
</p>

## Возможности

- **Отдельная плитка `GPS+` в шторке** с кастомной векторной иконкой прицела (и перечёркнутым вариантом в выключенном состоянии).
- **Мгновенное добавление плитки** на Android 13+ через `StatusBarManager.requestAddTileService()`.
- **Долгое нажатие на плитку** открывает экран статуса и настроек (`QS_TILE_PREFERENCES`).
- **Проверка фактического переключения**: если конкретная прошивка игнорирует запись `LOCATION_MODE`, приложение открывает системные настройки геолокации.
- **100% офлайн и без трекеров**: не запрашивает разрешение `INTERNET`, не читает координаты, не расходует заряд в фоне.

## Установка и разовая настройка

1. Скачайте `GPSPlusTile-v1.2.apk` (или `app-release.apk`) со страницы **Releases** и установите на смартфон.
2. Выдайте системное разрешение `WRITE_SECURE_SETTINGS` **один раз** (после этого ПК и Shizuku в фоне больше не нужны):

   **Через ПК (ADB):**
   ```bash
   adb shell pm grant com.bakhar.gpstoggle android.permission.WRITE_SECURE_SETTINGS
   ```

   **Прямо на телефоне (aShell / Shizuku):**
   ```bash
   pm grant com.bakhar.gpstoggle android.permission.WRITE_SECURE_SETTINGS
   ```

3. Откройте **GPS+ Tile**, убедитесь, что статус изменился на **«Выдано»**, и нажмите **«Добавить плитку в шторку»**.

## Особенности разных прошивок

| Прошивка / бренд | Что нужно включить в меню разработчика перед `pm grant` |
| --- | --- |
| **Honor / Huawei (MagicOS / EMUI)** | Обычная отладка по USB или Wi-Fi |
| **Samsung (One UI) / Google Pixel (AOSP)** | Обычная отладка по USB или Wi-Fi |
| **Xiaomi / Redmi / Poco (HyperOS / MIUI)** | «Отладка по USB» **и** «Отладка по USB (Настройки безопасности)» |
| **OPPO / Realme / OnePlus (ColorOS / Realme UI / OxygenOS)** | «Отключить мониторинг разрешений» (*Disable permission monitoring*) |

## Сборка из исходников

```bash
./gradlew assembleDebug
```

Для подписанной релизной сборки создайте `keystore.properties` в корне проекта (`storeFile`, `storePassword`, `keyAlias`, `keyPassword`) и выполните:

```bash
./gradlew assembleRelease bundleRelease
```

## Конфиденциальность и лицензия

- Политика конфиденциальности: [docs/privacy-policy.html](docs/privacy-policy.html) / [store/PRIVACY_POLICY.md](store/PRIVACY_POLICY.md)
- Лицензия: [MIT](LICENSE)
