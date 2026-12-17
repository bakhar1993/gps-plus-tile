## GPS+ Tile v1.2

Минималистичная офлайн-утилита с плиткой **GPS+** в шторке быстрых настроек для переключения системной геолокации без Root и фоновых сервисов (`minSdk 26`, `targetSdk 35`, `com.bakhar.gpstoggle`).

### Что внутри
- Плитка **GPS+** в шторке с кастомной векторной иконкой прицела (активная / перечёркнутая).
- Добавление плитки в шторку в одно нажатие на Android 13+ и поддержка долгого нажатия на плитку.
- Проверка фактического применения переключения GPS с фоллбэком на системные настройки геолокации.
- Готовые команды для выдачи `WRITE_SECURE_SETTINGS` (ADB и aShell/Shizuku) и памятка по прошивкам (Honor, Samsung, Pixel, Xiaomi/HyperOS, OPPO/Realme/OnePlus).
- Полностью офлайн (без разрешения `INTERNET`, без рекламы и трекеров).

### Быстрая настройка после установки APK
Выдайте право один раз через ПК (ADB):
```bash
adb shell pm grant com.bakhar.gpstoggle android.permission.WRITE_SECURE_SETTINGS
```
Или прямо на смартфоне через aShell / Shizuku:
```bash
pm grant com.bakhar.gpstoggle android.permission.WRITE_SECURE_SETTINGS
```

### Контрольная сумма (SHA-256)
- `GPSPlusTile-v1.2.apk`: `AD3AAE26179EEF6DB0C96D7832E3D717EB3C4EDC3C6BBF27DB844CEDBB448BAA`
