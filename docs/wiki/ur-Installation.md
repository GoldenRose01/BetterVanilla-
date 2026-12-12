# تنصیب

زبانیں: [Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)

## ضروریات

- Minecraft Java **26.4**۔
- Fabric Loader **0.20.1** یا اس سے نیا۔
- Fabric API **0.169.3+26.4**۔
- Java **25**۔

## کون سا JAR تنصیب کریں

BetterVanilla+ ایک ہی JAR ہے: `BetterVanilla+-<ورژن>-26.4.jar`۔ تمام خصوصیات اسی کے اندر ہیں۔ ہر خصوصیت کو `config/bettervanilla/config.json` میں یا `/gameset` سے آن یا آف کریں۔

| خصوصیت | مواد | ڈیفالٹ |
|---|---|---|
| elevators | لفٹیں | آن |
| beacon | بیکن پر سنہری سیب | آن |
| cauldrons | کڑاہیاں | آن |
| treecut | درخت کاٹنا | آن |
| keepinventory | ذاتی keep-inventory | آن |
| villagertrade | گاؤں والوں کی تجارت کا ایڈیٹر | آن |
| underwatertorch | پانی کے نیچے چمکتی مشعل | آف |
| glisteringmelon | چمکتے تربوز کا بلاک | آف |
| trainingdummy | تربیتی پتلا | آف |
| sniffer | Sniffer کا کھدائی کا مال | آف |
| dyes | اضافی رنگ | آف |
| farmtools | لکڑی کی درانتی | آف |
| recipes | ویننلا سیان اور نارنجی رنگ کی ترکیبیں، تبدیل کی جا سکتی ہیں | آف |

## تنصیب کے مراحل

1. Minecraft 26.4 کے لیے Fabric Loader تنصیب کریں۔
2. Fabric API اور `BetterVanilla+-<ورژن>-26.4.jar` کو `mods` فولڈر میں کاپی کریں۔
3. کوئی بھی 1.1.0 JAR یا پرانا تقسیم شدہ BetterVanilla+ JAR ہٹائیں۔ دیکھیں [منتقلی](ur-Migration.md)۔
4. Fabric پروفائل کے ساتھ Minecraft شروع کریں اور جو خصوصیات چاہئیں انہیں آن کریں۔

## سرور اور کلائنٹ

سرور اور ہر جڑنے والے کلائنٹ پر ایک ہی JAR تنصیب کریں۔ کمانڈز اور سیٹنگز سرور پر چلتی ہیں؛ لفٹ کے ذرات کلائنٹ پر نظر آنے والا اثر ہیں۔

## سورس سے بلڈ

JDK 25 کے ساتھ `./gradlew build` چلائیں (Windows پر `gradlew.bat build`)۔ JAR `core/build/libs/` میں ہوتا ہے۔ خودکار بلڈز ریپوزیٹری کے **Actions** ٹیب میں دستیاب ہیں۔

---

## فہرست

- [ہوم](ur-Home.md)
- [تنصیب](ur-Installation.md)
- [لفٹیں](Ascensori.md)
- [ترکیبیں](Ricette.md)
- [کڑاہیاں](Calderoni.md)
- [بیکن بونس](Beacon.md)
- [کمانڈز](ur-Commands.md)
- [منتقلی](ur-Migration.md)
- [ورژن 1.1.0](Versione-1.1.0.md)
- [مطابقت](ur-Compatibility.md)
- [اکثر پوچھے گئے سوالات](ur-FAQ.md)

[ریپوزیٹری](https://github.com/GoldenRose01/BetterVanilla-) | [مسئلہ رپورٹ کریں](https://github.com/GoldenRose01/BetterVanilla-/issues)
