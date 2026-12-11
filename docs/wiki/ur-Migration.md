# 1.1.0 JAR سے core اور sub-mods میں منتقلی

زبانیں: [Italiano](Migrazione.md) | [English](en-Migration.md) | [Español](es-Migration.md) | [简体中文](zh-Migration.md) | [हिन्दी](hi-Migration.md) | [العربية](ar-Migration.md) | [Português](pt-Migration.md) | [বাংলা](bn-Migration.md) | [Русский](ru-Migration.md) | [اردو](ur-Migration.md)

BetterVanilla+ 2.0 اب ایک JAR نہیں ہے۔ **core** اکیلا شروع ہوتا ہے اور کنفیگریشن اور `/gameset` رکھتا ہے۔ ہر فیچر ایک **sub-mod** ہے جسے core درکار ہے۔

## دنیا (world) کے لیے کیا نہیں بدلتا

- **بلاک اور آئٹم IDs۔** elevators `elevators:<قسم>_elevator` IDs اور `elevators:elevators` creative ٹیب برقرار رکھتے ہیں۔ 1.1.0 JAR سے محفوظ دنیا نئے elevators sub-mod کے ساتھ کھلتی ہے۔
- **کنفیگریشن۔** فائل `config/bettervanilla/config.json` ہی رہتی ہے، انہی کلیدوں کے ساتھ۔ جو sub-mods آپ انسٹال نہیں کرتے ان کی کلیدیں محفوظ رہتی ہیں۔
- **ذاتی KeepInventory۔** کھلاڑی کے ڈیٹا کی کلید `BetterVanillaKeepInventory` نہیں بدلتی۔
- **کمانڈز۔** `/gameset player keepinventory`، `/gameset villagertrade` اور `/gameset treecut` پہلے کی طرح کام کرتی ہیں۔

## JARs کو نہ ملائیں

core `breaks: elevators` کا اعلان کرتا ہے۔ اگر `mods` میں 1.1.0 JAR اور core دونوں ہوں تو Fabric گیم شروع نہیں کرتا اور عدم مطابقت کا پیغام دکھاتا ہے۔ core انسٹال کرنے سے پہلے 1.1.0 JAR ہٹائیں۔

## طریقہ کار

1. گیم یا سرور بند کریں اور دنیا کے فولڈر اور `config/` کا بیک اپ لیں۔
2. `mods/` سے `BetterVanilla+-1.1.0-26.3.jar` (یا 26.4 snapshot JAR) ہٹائیں۔
3. Fabric API اور **core** (`BetterVanilla+-core-2.0.0-alpha.1-26.4.jar`) انسٹال کریں۔
4. دنیا کے لیے درکار sub-mods انسٹال کریں۔ **elevator بلاکس والی دنیا کھولنے کے لیے `elevators` sub-mod انسٹال کریں**؛ ورنہ وہ بلاکس غائب ہوں گے۔
5. اسی طرح، glow torch، glistering melon یا training dummy والی دنیا کو (فعال ہونے پر) متعلقہ sub-mod درکار ہے۔
6. گیم شروع کریں اور لاگ میں registry کی خرابیاں چیک کریں۔

## Client اور سرور

سرور اور ہر client پر ایک ہی sub-mods ہونے چاہئیں۔ elevators sub-mod کے بغیر client پر elevators نامعلوم بلاکس کے طور پر دکھائی دیں گے۔

## تصدیق

دنیا کی اپڈیٹ کا ٹیسٹ `docs/FEATURE_STATUS.md` میں بیان ہے۔ حقیقی دنیا کی کاپی پر اسے چلانے سے پہلے اپڈیٹ کو سپورٹڈ نہ سمجھیں۔
