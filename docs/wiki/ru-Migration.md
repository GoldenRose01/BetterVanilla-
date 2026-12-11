# Миграция с JAR 1.1.0 на core и sub-mod'ы

Языки: [Italiano](Migrazione.md) | [English](en-Migration.md) | [Español](es-Migration.md) | [简体中文](zh-Migration.md) | [हिन्दी](hi-Migration.md) | [العربية](ar-Migration.md) | [Português](pt-Migration.md) | [বাংলা](bn-Migration.md) | [Русский](ru-Migration.md) | [اردو](ur-Migration.md)

BetterVanilla+ 2.0 — это уже не один JAR. **Core** запускается сам по себе и содержит конфигурацию и `/gameset`. Каждая функция — это **sub-mod**, которому нужен core.

## Что для миров не меняется

- **ID блоков и предметов.** Лифты сохраняют ID `elevators:<вариант>_elevator` и вкладку `elevators:elevators`. Мир, сохранённый с JAR 1.1.0, открывается с новым sub-mod'ом elevators.
- **Конфигурация.** Файл остаётся `config/bettervanilla/config.json` с теми же ключами. Ключи sub-mod'ов, которые вы не устанавливаете, сохраняются.
- **Личное KeepInventory.** Ключ данных игрока `BetterVanillaKeepInventory` не меняется.
- **Команды.** `/gameset player keepinventory`, `/gameset villagertrade` и `/gameset treecut` работают как прежде.

## Не смешивайте JAR

Core объявляет `breaks: elevators`. Если в `mods` есть и JAR 1.1.0, и core, Fabric не запускает игру и показывает сообщение о несовместимости. Удалите JAR 1.1.0 перед установкой core.

## Порядок действий

1. Закройте игру или сервер и сделайте резервную копию папки мира и `config/`.
2. Удалите из `mods/` файл `BetterVanilla+-1.1.0-26.3.jar` (или JAR снапшота 26.4).
3. Установите Fabric API и **core** (`BetterVanilla+-core-2.0.0-alpha.1-26.4.jar`).
4. Установите sub-mod'ы, нужные миру. **Чтобы открыть мир с блоками лифтов, установите sub-mod `elevators`**; без него эти блоки будут отсутствовать.
5. Аналогично, миру с светящимися факелами, сверкающими дынями или манекенами (когда они включены) нужен соответствующий sub-mod.
6. Запустите игру и проверьте лог на ошибки регистрации.

## Клиент и сервер

Сервер и каждый клиент должны иметь одинаковые sub-mod'ы. Клиент без sub-mod'а лифтов видит лифты как неизвестные блоки.

## Проверка

Тест обновления мира описан в `docs/FEATURE_STATUS.md`. Не считайте обновление поддерживаемым, пока он не выполнен на копии реального мира.
