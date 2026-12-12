# Установка

Языки: [Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)

## Требования

- Minecraft Java **26.4**.
- Fabric Loader **0.20.1** или новее.
- Fabric API **0.169.3+26.4**.
- Java **25**.

## Какой JAR установить

BetterVanilla+ — это один JAR: `BetterVanilla+-<версия>-26.4.jar`. Все функции находятся внутри него. Каждую функцию можно включить или выключить в `config/bettervanilla/config.json` или командой `/gameset`.

| Функция | Содержимое | По умолчанию |
|---|---|---|
| elevators | лифты | включена |
| beacon | золотое яблоко на маяках | включена |
| cauldrons | котлы | включена |
| treecut | рубка деревьев | включена |
| keepinventory | личное сохранение инвентаря | включена |
| villagertrade | редактор сделок жителей | включена |
| underwatertorch | подводный светящийся факел | выключена |
| glisteringmelon | блок блестящего арбуза | выключена |
| trainingdummy | тренировочный манекен | выключена |
| sniffer | добыча Сниффера | выключена |
| dyes | дополнительные красители | выключена |
| farmtools | деревянный серп | выключена |
| recipes | ванильные рецепты голубого и оранжевого красителей, заменяемые | выключена |

## Установка

1. Установите Fabric Loader для Minecraft 26.4.
2. Скопируйте Fabric API и `BetterVanilla+-<версия>-26.4.jar` в папку `mods`.
3. Удалите JAR 1.1.0 или старые раздельные JAR BetterVanilla+. См. [Миграция](ru-Migration.md).
4. Запустите Minecraft с профилем Fabric и включите нужные функции.

## Сервер и клиент

Установите один и тот же JAR на сервер и на каждый клиент, который к нему подключается. Команды и настройки выполняются на сервере; частицы лифтов — эффект на стороне клиента.

## Сборка из исходников

С JDK 25 выполните `./gradlew build` (в Windows `gradlew.bat build`). JAR находится в `core/build/libs/`. Автоматические сборки доступны на вкладке **Actions** репозитория.

---

## Содержание

- [Главная](ru-Home.md)
- [Установка](ru-Installation.md)
- [Лифты](Ascensori.md)
- [Рецепты](Ricette.md)
- [Котлы](Calderoni.md)
- [Бонус маяка](Beacon.md)
- [Команды](ru-Commands.md)
- [Миграция](ru-Migration.md)
- [Версия 1.1.0](Versione-1.1.0.md)
- [Совместимость](ru-Compatibility.md)
- [Частые вопросы](ru-FAQ.md)

[Репозиторий](https://github.com/GoldenRose01/BetterVanilla-) | [Сообщить о проблеме](https://github.com/GoldenRose01/BetterVanilla-/issues)
