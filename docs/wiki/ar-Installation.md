# التثبيت

اللغات: [Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)

## المتطلبات

- Minecraft Java **26.4**.
- Fabric Loader **0.20.1** أو أحدث.
- Fabric API **0.169.3+26.4**.
- Java **25**.

## أي ملف JAR تثبّت

BetterVanilla+ ملف JAR واحد: `BetterVanilla+-<الإصدار>-26.4.jar`. كل الميزات موجودة داخله. شغّل كل ميزة أو أوقفها في `config/bettervanilla/config.json` أو عبر `/gameset`.

| الميزة | المحتوى | الافتراضي |
|---|---|---|
| elevators | المصاعد | مفعّلة |
| beacon | تفاحة ذهبية على المنارات | مفعّلة |
| cauldrons | القدور | مفعّلة |
| treecut | قطع الأشجار | مفعّلة |
| keepinventory | الاحتفاظ الشخصي بالمخزون | مفعّلة |
| villagertrade | محرر تجارة القرويين | مفعّلة |
| underwatertorch | مشعل مضيء تحت الماء | معطّلة |
| glisteringmelon | كتلة بطيخ لامع | معطّلة |
| trainingdummy | دمية التدريب | معطّلة |
| sniffer | غنائم السنيفر | معطّلة |
| dyes | أصباغ إضافية | معطّلة |
| farmtools | منجل خشبي | معطّلة |
| recipes | وصفات الصبغ السماوي والبرتقالي الأصلية، قابلة للاستبدال | معطّلة |

## التثبيت

1. ثبّت Fabric Loader لـ Minecraft 26.4.
2. انسخ Fabric API و`BetterVanilla+-<الإصدار>-26.4.jar` إلى مجلد `mods`.
3. أزل أي ملف JAR من الإصدار 1.1.0 أو ملف BetterVanilla+ المقسّم القديم. راجع [الترحيل](ar-Migration.md).
4. شغّل Minecraft بملف تعريف Fabric وفعّل الميزات التي تريدها.

## الخادم والعميل

ثبّت الملف نفسه على الخادم وعلى كل عميل يتصل به. الأوامر والإعدادات تعمل على الخادم؛ جسيمات المصاعد تأثير على جهة العميل.

## البناء من المصدر

مع JDK 25 شغّل `./gradlew build` (على Windows: `gradlew.bat build`). ملف JAR موجود في `core/build/libs/`. البنايات الآلية متاحة في تبويب **Actions** بالمستودع.

---

## المحتويات

- [الرئيسية](ar-Home.md)
- [التثبيت](ar-Installation.md)
- [المصاعد](Ascensori.md)
- [الوصفات](Ricette.md)
- [القدور](Calderoni.md)
- [مكافأة المنارة](Beacon.md)
- [الأوامر](ar-Commands.md)
- [الترحيل](ar-Migration.md)
- [الإصدار 1.1.0](Versione-1.1.0.md)
- [التوافق](ar-Compatibility.md)
- [الأسئلة الشائعة](ar-FAQ.md)

[المستودع](https://github.com/GoldenRose01/BetterVanilla-) | [الإبلاغ عن مشكلة](https://github.com/GoldenRose01/BetterVanilla-/issues)
