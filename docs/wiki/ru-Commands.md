# Команды

Языки: [Italiano](Comandi.md) | [English](en-Commands.md) | [Español](es-Commands.md) | [简体中文](zh-Commands.md) | [हिन्दी](hi-Commands.md) | [العربية](ar-Commands.md) | [Português](pt-Commands.md) | [বাংলা](bn-Commands.md) | [Русский](ru-Commands.md) | [اردو](ur-Commands.md)

Все команды `/gameset` требуют право `COMMANDS_GAMEMASTER`. Core регистрирует один корень `/gameset`; каждый установленный sub-mod добавляет свою ветку, поэтому отображаются только команды установленных sub-mod'ов.

## Личное KeepInventory (`keepinventory`)

```text
/gameset player keepinventory on <игрок>
/gameset player keepinventory off <игрок>
```

Сохраняет или не сохраняет инвентарь и опыт указанного игрока при смерти. Настройка личная, не зависит от игрового правила `keepInventory` и хранится с данными игрока. Игрок должен быть в сети.

## Редактор торговли жителей (`villagertrade`)

```text
/gameset villagertrade
```

Открывает редактор ближайшего жителя в радиусе около 16 блоков по горизонтали. Можно создавать, изменять и удалять предложения, задавая предмет и количество платы, необязательную вторую плату, результат и максимальное число использований. Возьмите предмет и щёлкните его слот: меню копирует тип, не расходуя предмет в руке.

## Рубка деревьев (`treecut`)

```text
/gameset treecut off
/gameset treecut fell
/gameset treecut chop
```

Задаёт режим рубки топором при приседании: `off` (обычное разрушение), `fell` (по одному бревну, дерево падает) или `chop` (всё дерево). Режим сохраняется в `config/bettervanilla/config.json`.

## Необязательные функции (`underwatertorch`, `glisteringmelon`, `trainingdummy`)

```text
/gameset glow_torch [on|off]
/gameset glistering_melon_block [on|off]
/gameset training_dummy [on|off]
```

Без аргумента показывает текущее состояние. С `on` или `off` меняет переключатель. Рецепты тоже меняются: после этого выполните `/reload` (или перезапустите сервер). Все необязательные функции по умолчанию выключены.


## Добыча Sniffer при раскопках (`sniffer`)

```text
/gameset sniffer_loot [on|off]
```

При включении Sniffer, раскапывающий пустыни или холодные биомы, находит добычу этого биома. По умолчанию `off`. После изменения выполните `/reload`.


## Дополнительные красители (`dyes`) и деревянная серп (`farmtools`)

```text
/gameset dyes [on|off]
/gameset farmtools [on|off]
```

Открывают рецепты четырёх красителей (янтарный, аква, индиго, бордовый) и деревянного серпа. По умолчанию `off`. После изменения выполните `/reload`.

При включённом переключателе серп в основной руке позволяет серпу во второй руке атаковать цель (правый клик по сущности, перезарядка 12 тиков). Деревянный серп: урон +1, скорость атаки −2,4.

## Рецепты ванильных красителей (`recipes`)

```text
/gameset disable_cyan_pitcher_dye [on|off]
/gameset disable_orange_torchflower_dye [on|off]
```

Скрывает ванильные рецепты голубого (из Pitcher Plant) и оранжевого (из Torchflower) красителей, чтобы они не конкурировали с дополнительными красителями. По умолчанию `off`. После изменения выполните `/reload`.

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
