# انسٹالیشن

زبانیں: [Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)

## ضروریات

- Minecraft Java **26.3**۔
- Fabric Loader **0.19.5** یا اس کے بعد کا۔
- Fabric API **0.169.0+26.3**۔
- Java **25**۔

## کون سے JAR انسٹال کریں

ہمیشہ **core** انسٹال کریں، پھر صرف ضروری sub-mods شامل کریں۔ sub-mods ایک دوسرے پر انحصار نہیں کرتے۔

| JAR | مواد | ضروری |
|---|---|---|
| `BetterVanilla+-core-<ورژن>-26.3.jar` | کنفیگریشن اور `/gameset` | ہاں |
| `BetterVanilla+-elevators-<ورژن>-26.3.jar` | elevators | نہیں |
| `BetterVanilla+-beacon-<ورژن>-26.3.jar` | beacon پر سنہرا سیب | نہیں |
| `BetterVanilla+-cauldrons-<ورژن>-26.3.jar` | cauldrons | نہیں |
| `BetterVanilla+-treecut-<ورژن>-26.3.jar` | درخت کاٹنا | نہیں |
| `BetterVanilla+-keepinventory-<ورژن>-26.3.jar` | ذاتی keep-inventory | نہیں |
| `BetterVanilla+-villagertrade-<ورژن>-26.3.jar` | villager ٹریڈ ایڈیٹر | نہیں |
| `BetterVanilla+-underwatertorch-<ورژن>-26.3.jar` | پانی کے اندر glow torch (اختیاری، بند) | نہیں |
| `BetterVanilla+-glisteringmelon-<ورژن>-26.3.jar` | glistering melon block (اختیاری، بند) | نہیں |
| `BetterVanilla+-trainingdummy-<ورژن>-26.3.jar` | training dummy (اختیاری، بند) | نہیں |
| `BetterVanilla+-sniffer-<ورژن>-26.3.jar` | Sniffer لوٹ (اختیاری، بند) | نہیں |
| `BetterVanilla+-dyes-<ورژن>-26.3.jar` | اضافی رنگ (اختیاری، بند) | نہیں |
| `BetterVanilla+-farmtools-<ورژن>-26.3.jar` | لکڑی کی درانتی (اختیاری، بند) | نہیں |
| `BetterVanilla+-recipes-<ورژن>-26.3.jar` | ونیلا سیان/نارنجی رنگ کی ترکیبیں (اختیاری، بند) | نہیں |

ہر sub-mod کو core درکار ہے۔

## انسٹال کریں

1. Minecraft 26.3 کے لیے Fabric Loader انسٹال کریں۔
2. Fabric API، core اور منتخب sub-mods کو `mods` فولڈر میں کاپی کریں۔
3. کوئی بھی 1.1.0 JAR ہٹا دیں۔ core اس کے ساتھ شروع نہیں ہوتا۔ دیکھیں [Migration](ur-Migration.md)۔
4. Fabric پروفائل کے ساتھ Minecraft شروع کریں۔

## سرور اور client

سرور اور ہر جڑنے والے client پر وہی sub-mods انسٹال کریں۔ غائب sub-mod کے بلاکس نامعلوم بلاکس کے طور پر ظاہر ہوں گے۔ کمانڈز اور ترتیبات سرور پر چلتی ہیں؛ elevator کے ذرات elevators sub-mod کا client اثر ہیں۔

## سورس سے بلڈ

JDK 25 کے ساتھ `./gradlew build` چلائیں (Windows پر `gradlew.bat build`)۔ تمام ماڈیولز کے JAR `*/build/libs/` میں ہوں گے۔ خودکار بلڈز ریپوزٹری کے **Actions** ٹیب میں دستیاب ہیں۔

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
