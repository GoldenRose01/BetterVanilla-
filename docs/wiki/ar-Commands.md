# الأوامر

اللغات: [Italiano](Comandi.md) | [English](en-Commands.md) | [Español](es-Commands.md) | [简体中文](zh-Commands.md) | [हिन्दी](hi-Commands.md) | [العربية](ar-Commands.md) | [Português](pt-Commands.md) | [বাংলা](bn-Commands.md) | [Русский](ru-Commands.md) | [اردو](ur-Commands.md)

تتطلب كل أوامر `/gameset` صلاحية `COMMANDS_GAMEMASTER`. يسجّل core أمر `/gameset` واحدًا؛ وتضيف كل إضافة فرعية مثبّتة فرعها الخاص، فلا تظهر إلا أوامر الإضافات المثبّتة.

## KeepInventory الشخصي (`keepinventory`)

```text
/gameset player keepinventory on <اللاعب>
/gameset player keepinventory off <اللاعب>
```

يحدد الاحتفاظ بمخزون اللاعب المحدد وخبرته عند الموت أو عدمه. الإعداد شخصي ومستقل عن قاعدة `keepInventory` ويُحفظ مع بيانات اللاعب. يجب أن يكون اللاعب متصلًا.

## محرر تجارة القرويين (`villagertrade`)

```text
/gameset villagertrade
```

يفتح محرر أقرب قروي ضمن نحو 16 كتلة أفقيًا. أنشئ العروض أو عدّلها أو احذفها، مع تحديد عنصر التكلفة وكميته، وتكلفة ثانية اختيارية، والناتج، والحد الأقصى لعدد الاستخدامات. التقط عنصرًا وانقر خانته: تنسخ القائمة النوع دون استهلاك العنصر في يدك.

## قطع الأشجار (`treecut`)

```text
/gameset treecut off
/gameset treecut fell
/gameset treecut chop
```

يحدد وضع القطع بالفأس أثناء التسلل: `off` (الكسر الأصلي)، أو `fell` (جذع واحد في كل مرة فتسقط الشجرة)، أو `chop` (الشجرة كاملة). يُحفظ الوضع في `config/bettervanilla/config.json`.

## الميزات الاختيارية (`underwatertorch`، `glisteringmelon`، `trainingdummy`)

```text
/gameset glow_torch [on|off]
/gameset glistering_melon_block [on|off]
/gameset training_dummy [on|off]
```

بدون وسيط يعرض الحالة الحالية. مع `on` أو `off` يغيّر المفتاح. تتغير الوصفات أيضًا: نفّذ بعد ذلك `/reload` (أو أعد تشغيل الخادم). كل الميزات الاختيارية معطّلة افتراضيًا.


## غنائم حفر السنيفر (`sniffer`)

```text
/gameset sniffer_loot [on|off]
```

عند التفعيل، يجد السنيفر الذي يحفر في الصحاري أو البيئات الباردة غنائم ذلك البيوم. الافتراضي `off`. نفّذ `/reload` بعد التغيير.


## أصباغ إضافية (`dyes`) ومنجل خشبي (`farmtools`)

```text
/gameset dyes [on|off]
/gameset farmtools [on|off]
```

تفتح وصفات الأصباغ الأربعة (العنبر والماء والنيلي والبني المحمر) والمنجل الخشبي. الافتراضي `off`. نفّذ `/reload` بعد التغيير.

عند تفعيل المفتاح، يتيح منجل في اليد الرئيسية للمنجل في اليد الثانية مهاجمة هدف (نقر أيمن على كيان، تهدئة 12 تكة). المنجل الخشبي: ضرر +1 وسرعة هجوم -2.4.

## وصفات الأصباغ الأصلية (`recipes`)

```text
/gameset disable_cyan_pitcher_dye [on|off]
/gameset disable_orange_torchflower_dye [on|off]
```

تخفي وصفتي الصبغ السماوي (من Pitcher Plant) والبرتقالي (من Torchflower) الأصليتين حتى لا تتنافسا مع الأصباغ الإضافية. الافتراضي `off`. نفّذ `/reload` بعد التغيير.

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
