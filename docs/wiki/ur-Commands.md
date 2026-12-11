# کمانڈز

زبانیں: [Italiano](Comandi.md) | [English](en-Commands.md) | [Español](es-Commands.md) | [简体中文](zh-Commands.md) | [हिन्दी](hi-Commands.md) | [العربية](ar-Commands.md) | [Português](pt-Commands.md) | [বাংলা](bn-Commands.md) | [Русский](ru-Commands.md) | [اردو](ur-Commands.md)

تمام `/gameset` کمانڈز کے لیے `COMMANDS_GAMEMASTER` اجازت درکار ہے۔ core ایک ہی `/gameset` روٹ رجسٹر کرتا ہے؛ ہر انسٹال شدہ sub-mod اپنی شاخ شامل کرتا ہے، اس لیے صرف انسٹال شدہ sub-mods کی کمانڈز دکھائی دیتی ہیں۔

## ذاتی KeepInventory (`keepinventory`)

```text
/gameset player keepinventory on <کھلاڑی>
/gameset player keepinventory off <کھلاڑی>
```

دیے گئے کھلاڑی کے موت پر انوینٹری اور تجربہ برقرار رکھنے یا نہ رکھنے کو فعال یا غیر فعال کرتا ہے۔ یہ ترتیب ذاتی ہے، `keepInventory` گیم رول سے آزاد ہے، اور کھلاڑی کے ڈیٹا کے ساتھ محفوظ ہوتی ہے۔ کھلاڑی آن لائن ہونا چاہیے۔

## Villager ٹریڈ ایڈیٹر (`villagertrade`)

```text
/gameset villagertrade
```

افقی طور پر تقریباً 16 بلاکس کے اندر قریب ترین villager کا ایڈیٹر کھولتا ہے۔ آفرز بنائیں، بدلیں یا حذف کریں: لاگت کی چیز اور مقدار، اختیاری دوسری لاگت، نتیجہ، اور زیادہ سے زیادہ استعمال کی تعداد۔ کوئی چیز اٹھا کر اس کے سلاٹ پر کلک کریں: مینو قسم کاپی کرتا ہے، ہاتھ میں موجود چیز خرچ نہیں ہوتی۔

## درخت کاٹنا (`treecut`)

```text
/gameset treecut off
/gameset treecut fell
/gameset treecut chop
```

sneak کرتے ہوئے کلہاڑی سے کاٹنے کا طریقہ طے کرتا ہے: `off` (vanilla توڑ پھوڑ)، `fell` (ایک وقت میں ایک لاگ، درخت گرتا ہے) یا `chop` (پورا درخت)۔ یہ موڈ `config/bettervanilla/config.json` میں محفوظ ہوتا ہے۔

## اختیاری فیچرز (`underwatertorch`، `glisteringmelon`، `trainingdummy`)

```text
/gameset glow_torch [on|off]
/gameset glistering_melon_block [on|off]
/gameset training_dummy [on|off]
```

بغیر آرگومنٹ کے موجودہ حالت دکھاتا ہے۔ `on` یا `off` کے ساتھ سوئچ بدلتا ہے۔ ترکیبیں بھی بدلتی ہیں: اس کے بعد `/reload` چلائیں (یا سرور دوبارہ شروع کریں)۔ تمام اختیاری فیچرز پہلے سے بند ہیں۔


## Sniffer کھدائی کا لوٹ (`sniffer`)

```text
/gameset sniffer_loot [on|off]
```

فعال ہونے پر، صحرا یا ٹھنڈے بایوم میں کھدائی کرنے والا Sniffer اس بایوم کا لوٹ پاتا ہے۔ ڈیفالٹ `off` ہے۔ تبدیلی کے بعد `/reload` چلائیں۔


## اضافی رنگ (`dyes`) اور لکڑی کی درانتی (`farmtools`)

```text
/gameset dyes [on|off]
/gameset farmtools [on|off]
```

چار رنگوں (امبر، ایکوا، انڈیگو، میرون) اور لکڑی کی درانتی کی ترکیبیں کھولتے ہیں۔ ڈیفالٹ `off` ہے۔ تبدیلی کے بعد `/reload` چلائیں۔

سوئچ آن ہونے پر مرکزی ہاتھ کی درانتی دوسرے ہاتھ کی درانتی کو ہدف پر حملہ کرنے دیتی ہے (کسی ہستی پر دائیں کلک، 12 ٹک کولڈاؤن)۔ لکڑی کی درانتی: نقصان +1، حملے کی رفتار -2.4۔

## ونیلا رنگوں کی ترکیبیں (`recipes`)

```text
/gameset disable_cyan_pitcher_dye [on|off]
/gameset disable_orange_torchflower_dye [on|off]
```

اضافی رنگوں سے ٹکراؤ سے بچنے کے لیے Pitcher Plant سے سیان اور Torchflower سے نارنجی رنگ کی ونیلا ترکیبیں چھپاتا ہے۔ ڈیفالٹ `off`۔ تبدیلی کے بعد `/reload` چلائیں۔

---

## فہرست

- [مرکزی صفحہ](ur-Home.md)
- [انسٹالیشن](ur-Installation.md)
- [Elevators](ur-Elevators.md)
- [ترکیبیں](ur-Recipes.md)
- [Cauldrons](ur-Cauldrons.md)
- [Beacon](ur-Beacon.md)
- [کمانڈز](ur-Commands.md)
- [Migration](ur-Migration.md)
- [ورژن 1.1.0](ur-Release-1.1.0.md)
- [مطابقت](ur-Compatibility.md)
- [عام سوالات](ur-FAQ.md)

[ریپوزٹری](https://github.com/GoldenRose01/BetterVanilla-) | [مسئلہ رپورٹ کریں](https://github.com/GoldenRose01/BetterVanilla-/issues)
