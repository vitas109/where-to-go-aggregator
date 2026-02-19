# Куда сходить - Android приложение

Мобильное приложение-агрегатор мест для отдыха в городах России.

## Возможности

- **Главная страница (Новости)** - отображение последних событий в местах
- **Поиск** - поиск мест с фильтрами по городу, типу места, круглосуточности и сортировкой по рейтингу
- **Каталог** - выбор из плиток по категориям с списком мест внутри
- **Отзывы** - возможность оставить отзыв о месте с оценкой
- **Мне повезёт** - случайный выбор места по городу и категории
- **О приложении** - версия приложения, автор (vitas109), ссылка на GitHub

## Поддерживаемые категории мест

- Кафе
- Рестораны
- Квесты
- Клубы
- Бары
- Парки аттракционов
- Музеи
- Театры
- Выставки

## Города

- Москва
- Санкт-Петербург
- Казань
- Сочи
- Екатеринбург

## Технологии

- **Язык приложения**: Kotlin
- **Язык автотестов**: java и Kotlin (отдельные тесты на каждом языке)
- **Минимальная версия Android**: API 24 (Android 7.0)
- **Целевая версия Android**: API 31 (Android 12)
- **Архитектура**: MVVM с использованием Navigation Component
- **Сборка**: Gradle 7.5 с Android Gradle Plugin 7.0.4

## Структура проекта

```
app/
├── src/main/
│   ├── java/com/wheretogo/app/
│   │   ├── MainActivity.kt
│   │   ├── data/
│   │   │   └── PlaceRepository.kt
│   │   ├── model/
│   │   │   ├── Category.kt
│   │   │   ├── Place.kt
│   │   │   ├── Review.kt
│   │   │   └── News.kt
│   │   └── ui/
│   │       ├── news/
│   │       ├── search/
│   │       ├── catalog/
│   │       ├── detail/
│   │       ├── reviews/
│   │       ├── lucky/
│   │       └── about/
│   └── res/
│       ├── layout/
│       ├── navigation/
│       ├── menu/
│       └── values/
├── src/androidTest/
│   ├── kotlin/com/wheretogo/app/
│   │   ├── MainActivityTestKotlin.kt
│   │   └── pages/
│   └── java/com/wheretogo/app/
│       ├── MainActivityTestJava.java
│       └── pages/
```

## UI Тесты

Проект включает UI автотесты, написанные на двух языках:
- **Kotlin** - `MainActivityTestKotlin.kt`
- **Java** - `MainActivityTestJava.java`

Оба тестовых файла используют паттерн **Page Object Model** для лучшей поддержки и читаемости тестов.

### Запуск тестов

```bash
./gradlew connectedAndroidTest
```

## Скачать APK

### Прямая ссылка для скачивания

[![Download APK](https://img.shields.io/badge/Download-APK-blue?style=for-the-badge)](https://github.com/vitas109/where-to-go-aggregator/releases/download/v1.0/app-debug.apk)

> **Примечание:** Ссылка выше станет активной после создания Release на GitHub

### Альтернативный способ

Скомпилированный APK доступен локально по адресу:
`app/build/outputs/apk/debug/app-debug.apk`

## Сборка APK

### Требования

- Java 11 (или выше)
- Android SDK

### Команда сборки

```bash
./gradlew assembleDebug
```

Скомпилированный APK будет доступен по адресу:
`app/build/outputs/apk/debug/app-debug.apk`

## Автор

- Автор: vitas109
- GitHub: https://github.com/vitas109

## Версия

- Версия: 1.0

## Лицензия

MIT License
