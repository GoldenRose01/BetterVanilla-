# التثبيت

اللغات: [Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)

## المتطلبات

- Minecraft Java **26.3**.
- Fabric Loader **0.19.5** أو أحدث.
- Fabric API **0.169.0+26.3**.
- Java **25**.

## أي ملفات JAR تثبّت

ثبّت دائمًا **core**، ثم أضف الإضافات الفرعية التي تحتاجها فقط. الإضافات الفرعية لا تعتمد على بعضها.

| الملف | المحتوى | مطلوب |
|---|---|---|
| `BetterVanilla+-core-<الإصدار>-26.3.jar` | الإعدادات و`/gameset` | نعم |
| `BetterVanilla+-elevators-<الإصدار>-26.3.jar` | المصاعد | لا |
| `BetterVanilla+-beacon-<الإصدار>-26.3.jar` | تفاحة ذهبية على المنارات | لا |
| `BetterVanilla+-cauldrons-<الإصدار>-26.3.jar` | الأحواض | لا |
| `BetterVanilla+-treecut-<الإصدار>-26.3.jar` | قطع الأشجار | لا |
| `BetterVanilla+-keepinventory-<الإصدار>-26.3.jar` | الاحتفاظ الشخصي بالمخزون | لا |
| `BetterVanilla+-villagertrade-<الإصدار>-26.3.jar` | محرر تجارة القرويين | لا |
| `BetterVanilla+-underwatertorch-<الإصدار>-26.3.jar` | مشعل مضيء تحت الماء (اختياري، معطّل) | لا |
| `BetterVanilla+-glisteringmelon-<الإصدار>-26.3.jar` | كتلة بطيخ لامع (اختياري، معطّل) | لا |
| `BetterVanilla+-trainingdummy-<الإصدار>-26.3.jar` | دمية التدريب (اختياري، معطّلة) | لا |
| `BetterVanilla+-sniffer-<الإصدار>-26.3.jar` | غنائم السنيفر (اختياري، معطّل) | لا |
| `BetterVanilla+-dyes-<الإصدار>-26.3.jar` | أصباغ إضافية (اختياري، معطّل) | لا |
| `BetterVanilla+-farmtools-<الإصدار>-26.3.jar` | منجل خشبي (اختياري، معطّل) | لا |
| `BetterVanilla+-recipes-<الإصدار>-26.3.jar` | وصفات الصبغ السماوي/البرتقالي الأصلية (اختياري، معطّل) | لا |

كل إضافة فرعية تتطلب core.

## التثبيت

1. ثبّت Fabric Loader لـ Minecraft 26.3.
2. انسخ Fabric API وcore والإضافات الفرعية المختارة إلى مجلد `mods`.
3. أزل أي ملف JAR من الإصدار 1.1.0. لا يعمل core معه. راجع [الترحيل](ar-Migration.md).
4. شغّل Minecraft بملف تعريف Fabric.

## الخادم والعميل

ثبّت الإضافات الفرعية نفسها على الخادم وعلى كل عميل يتصل به. تظهر كتل الإضافة المفقودة ككتل مجهولة. تُنفَّذ الأوامر والإعدادات على الخادم؛ وجزيئات المصاعد تأثير على العميل من إضافة المصاعد.

## البناء من المصدر

مع JDK 25 شغّل `./gradlew build` (على Windows: `gradlew.bat build`). ملفات JAR لكل الوحدات في `*/build/libs/`. تتوفر البنايات الآلية في تبويب **Actions** بالمستودع.

---

## المحتويات

- [الرئيسية](ar-Home.md)
- [التثبيت](ar-Installation.md)
- [المصاعد](ar-Elevators.md)
- [الوصفات](ar-Recipes.md)
- [Cauldrons](ar-Cauldrons.md)
- [Beacon](ar-Beacon.md)
- [الأوامر](ar-Commands.md)
- [الترحيل](ar-Migration.md)
- [الإصدار 1.1.0](ar-Release-1.1.0.md)
- [التوافق](ar-Compatibility.md)
- [الأسئلة الشائعة](ar-FAQ.md)

[المستودع](https://github.com/GoldenRose01/BetterVanilla-) | [الإبلاغ عن مشكلة](https://github.com/GoldenRose01/BetterVanilla-/issues)
