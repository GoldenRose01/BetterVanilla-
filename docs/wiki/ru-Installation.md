# Установка

Языки: [Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)

## Требования

- Minecraft Java **26.3**.
- Fabric Loader **0.19.5** или новее.
- Fabric API **0.169.0+26.3**.
- Java **25**.

## Какие JAR устанавливать

Всегда устанавливайте **core**, затем добавляйте только нужные sub-mod'ы. Sub-mod'ы не зависят друг от друга.

| JAR | Содержимое | Обязательно |
|---|---|---|
| `BetterVanilla+-core-<версия>-26.3.jar` | конфигурация и `/gameset` | да |
| `BetterVanilla+-elevators-<версия>-26.3.jar` | лифты | нет |
| `BetterVanilla+-beacon-<версия>-26.3.jar` | золотое яблоко на маяках | нет |
| `BetterVanilla+-cauldrons-<версия>-26.3.jar` | котлы | нет |
| `BetterVanilla+-treecut-<версия>-26.3.jar` | рубка деревьев | нет |
| `BetterVanilla+-keepinventory-<версия>-26.3.jar` | личное сохранение инвентаря | нет |
| `BetterVanilla+-villagertrade-<версия>-26.3.jar` | редактор торговли жителей | нет |
| `BetterVanilla+-underwatertorch-<версия>-26.3.jar` | подводный светящийся факел (необязательный, выключен) | нет |
| `BetterVanilla+-glisteringmelon-<версия>-26.3.jar` | блок сверкающей дыни (необязательный, выключен) | нет |
| `BetterVanilla+-trainingdummy-<версия>-26.3.jar` | тренировочный манекен (необязательный, выключен) | нет |
| `BetterVanilla+-sniffer-<версия>-26.3.jar` | добыча Sniffer (необязательный, выключен) | нет |
| `BetterVanilla+-dyes-<версия>-26.3.jar` | дополнительные красители (необязательный, выключен) | нет |
| `BetterVanilla+-farmtools-<версия>-26.3.jar` | деревянный серп (необязательный, выключен) | нет |
| `BetterVanilla+-recipes-<версия>-26.3.jar` | ванильные рецепты голубого/оранжевого красителя (необязательный, выключен) | нет |

Каждому sub-mod'у нужен core.

## Установка

1. Установите Fabric Loader для Minecraft 26.3.
2. Скопируйте Fabric API, core и выбранные sub-mod'ы в папку `mods`.
3. Удалите JAR версии 1.1.0. Core не запускается вместе с ним. См. [Миграцию](ru-Migration.md).
4. Запустите Minecraft с профилем Fabric.

## Сервер и клиент

Установите одинаковые sub-mod'ы на сервер и на каждый подключающийся клиент. Блок из отсутствующего sub-mod'а отображается как неизвестный. Команды и настройки выполняются на сервере; частицы лифтов — эффект клиента sub-mod'а elevators.

## Сборка из исходников

С JDK 25 выполните `./gradlew build` (в Windows — `gradlew.bat build`). JAR всех модулей находятся в `*/build/libs/`. Автоматические сборки доступны на вкладке **Actions** репозитория.

---

## Содержание

- [Главная](ru-Home.md)
- [Установка](ru-Installation.md)
- [Лифты](ru-Elevators.md)
- [Рецепты](ru-Recipes.md)
- [Котлы](ru-Cauldrons.md)
- [Маяк](ru-Beacon.md)
- [Команды](ru-Commands.md)
- [Миграция](ru-Migration.md)
- [Версия 1.1.0](ru-Release-1.1.0.md)
- [Совместимость](ru-Compatibility.md)
- [Частые вопросы](ru-FAQ.md)

[Репозиторий](https://github.com/GoldenRose01/BetterVanilla-) | [Сообщить о проблеме](https://github.com/GoldenRose01/BetterVanilla-/issues)
