# Совместимость

Языки: [Italiano](Compatibilita.md) | [English](en-Compatibility.md) | [Español](es-Compatibility.md) | [简体中文](zh-Compatibility.md) | [हिन्दी](hi-Compatibility.md) | [العربية](ar-Compatibility.md) | [Português](pt-Compatibility.md) | [বাংলা](bn-Compatibility.md) | [Русский](ru-Compatibility.md) | [اردو](ur-Compatibility.md)

| Компонент | Требование |
|---|---|
| Minecraft Java | 26.3 |
| Mod loader | Fabric Loader 0.19.5 или новее |
| API | Fabric API 0.169.0+26.3 |
| Java | 25 |
| Мультиплеер | одинаковые sub-mod'ы на сервере и клиентах |

Версия 2.0 собрана только для Minecraft 26.3. Сборки 1.1.0 для 26.3 и 26.4 Snapshot 7 для версии 2.0 не пересобираются.

Core объявляет `breaks: elevators`: если монолитный JAR 1.1.0 установлен рядом с core, Fabric отказывается запускаться и показывает сообщение о несовместимости.

Текстуры и модели лифтов используют собственные ресурсы: замены ванильных ресурс-паков на них автоматически не действуют. Явные переопределения можно положить в `assets/elevators/`.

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
