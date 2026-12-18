# Boss Dashboard — MVP 1.0

Автономное Android-приложение для руководителей торговых компаний и магазинов.

## Зафиксированный стек
- Kotlin, Jetpack Compose, Material 3
- MVVM / Clean Architecture
- Room + SQLite (подключается следующим этапом)
- DataStore для настроек
- API 26+, compileSdk 36, targetSdk 35
- Dark/Light по системной теме
- Локализации: ru, en, uz
- Валюты: UZS, USD, EUR

## Что уже находится в стартовом каркасе
- Android application module
- Compose dashboard shell
- Карточки KPI и бизнес-предупреждений (пока демонстрационные)
- Базовые доменные модели Money, Business, Product, StockMovement, Sale

## Важно
Текущий экран содержит демонстрационные показатели. Он не является бухгалтерским расчётом и не должен использоваться для принятия финансовых решений. Room-сущности, DAO, репозитории, реальные расчёты, локализации и экспорт добавляются следующими итерациями.

## Сборка
См. `docs/BUILD_TERMUX_UBUNTU.md`.
