# Модуль 2 — практические задания 1–10

Проект Android на Kotlin и Jetpack Compose. Откройте каталог Module2 в Android Studio и дождитесь синхронизации Gradle. Для сборки требуются JDK 17 или новее, Android SDK Platform 35 и Android SDK Build-Tools 36.0.0.

## Запуск

- В Android Studio выберите конфигурацию `namedHelloDebug`, чтобы начать с приветствия «Привет, Андрей!».
- Конфигурация `nullHelloDebug` запускает самостоятельную версию приложения с надписью «Имя не задано».
- В приложении другие задания открываются из меню «Задания» в верхней панели. Задания 8 и 9 используют один экран трекера воды. Предпросмотры расположены в `Tasks1to5.kt`, `Tasks6to7.kt` и `Tasks8and10.kt`.

Команды из каталога проекта (Windows):

```powershell
.\gradlew.bat :app:assembleNamedHelloDebug
.\gradlew.bat :app:assembleNullHelloDebug
.\gradlew.bat :app:connectedNamedHelloDebugAndroidTest
```

Для последней команды нужен подключённый Android-эмулятор или устройство. В локальном архиве проекта папка `apk` содержит собранные APK обеих версий и инструментальных тестов. Исходный проект не содержит локальные настройки SDK или Gradle-кэш.

