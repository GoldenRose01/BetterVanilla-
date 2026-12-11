# কমান্ড

ভাষা: [Italiano](Comandi.md) | [English](en-Commands.md) | [Español](es-Commands.md) | [简体中文](zh-Commands.md) | [हिन्दी](hi-Commands.md) | [العربية](ar-Commands.md) | [Português](pt-Commands.md) | [বাংলা](bn-Commands.md) | [Русский](ru-Commands.md) | [اردو](ur-Commands.md)

সব `/gameset` কমান্ডের জন্য `COMMANDS_GAMEMASTER` অনুমতি লাগে। core একটিই `/gameset` মূল কমান্ড নিবন্ধন করে; ইনস্টল করা প্রতিটি sub-mod নিজের শাখা যোগ করে, তাই শুধু ইনস্টল করা sub-mod-এর কমান্ডগুলো দেখা যায়।

## ব্যক্তিগত KeepInventory (`keepinventory`)

```text
/gameset player keepinventory on <খেলোয়াড়>
/gameset player keepinventory off <খেলোয়াড়>
```

নির্দিষ্ট খেলোয়াড়ের মৃত্যুতে ইনভেন্টরি ও অভিজ্ঞতা রাখা বা না রাখা। এই সেটিং ব্যক্তিগত, `keepInventory` gamerule থেকে স্বতন্ত্র, এবং খেলোয়াড়ের ডেটার সাথে সংরক্ষিত হয়। খেলোয়াড়কে অনলাইনে থাকতে হবে।

## Villager ট্রেড সম্পাদক (`villagertrade`)

```text
/gameset villagertrade
```

অনুভূমিকভাবে প্রায় ১৬ ব্লকের মধ্যে নিকটতম villager-এর সম্পাদক খোলে। অফার তৈরি, সম্পাদনা বা মুছতে পারবেন: খরচের আইটেম ও পরিমাণ, ঐচ্ছিক দ্বিতীয় খরচ, ফলাফল এবং সর্বোচ্চ ব্যবহার সংখ্যা। কোনো আইটেম হাতে নিয়ে তার স্লটে ক্লিক করুন: মেনু ধরন কপি করে, হাতের আইটেম খরচ হয় না।

## গাছ কাটা (`treecut`)

```text
/gameset treecut off
/gameset treecut fell
/gameset treecut chop
```

স্নিক করে কুড়াল দিয়ে কাটার মোড ঠিক করে: `off` (vanilla ভাঙন), `fell` (একবারে একটি লগ, গাছ পড়ে যায়) বা `chop` (পুরো গাছ)। মোড `config/bettervanilla/config.json`-এ সংরক্ষিত হয়।

## ঐচ্ছিক ফিচার (`underwatertorch`, `glisteringmelon`, `trainingdummy`)

```text
/gameset glow_torch [on|off]
/gameset glistering_melon_block [on|off]
/gameset training_dummy [on|off]
```

আর্গুমেন্ট ছাড়া বর্তমান অবস্থা দেখায়। `on` বা `off` দিয়ে সুইচ বদলায়। রেসিপিও বদলায়: এরপর `/reload` চালান (বা সার্ভার রিস্টার্ট করুন)। সব ঐচ্ছিক ফিচার ডিফল্টে বন্ধ থাকে।


## Sniffer খননের লুট (`sniffer`)

```text
/gameset sniffer_loot [on|off]
```

চালু থাকলে মরুভূমি বা ঠান্ডা বায়োমে খননকারী Sniffer সেই বায়োমের লুট পায়। ডিফল্ট `off`। পরিবর্তনের পর `/reload` চালান।


## অতিরিক্ত রং (`dyes`) ও কাঠের কাস্তে (`farmtools`)

```text
/gameset dyes [on|off]
/gameset farmtools [on|off]
```

চারটি রঙের (অ্যাম্বার, অ্যাকোয়া, ইন্ডিগো, ম্যারুন) ও কাঠের কাস্তের রেসিপি খোলে। ডিফল্ট `off`। পরিবর্তনের পর `/reload` চালান।

সুইচ চালু থাকলে প্রধান হাতের কাস্তে দিয়ে দ্বিতীয় হাতের কাস্তে কোনো লক্ষ্যে আক্রমণ করতে পারে (কোনো সত্তায় ডান-ক্লিক, ১২ টিক কুলডাউন)। কাঠের কাস্তের আক্রমণ ক্ষতি +১ এবং আক্রমণের গতি -২.৪।

## ভ্যানিলা রঞ্জকের রেসিপি (`recipes`)

```text
/gameset disable_cyan_pitcher_dye [on|off]
/gameset disable_orange_torchflower_dye [on|off]
```

অতিরিক্ত রঞ্জকের সঙ্গে প্রতিদ্বন্দ্বিতা এড়াতে Pitcher Plant থেকে সায়ান এবং Torchflower থেকে কমলা রঞ্জকের ভ্যানিলা রেসিপি লুকায়। ডিফল্ট `off`। পরিবর্তনের পর `/reload` চালান।

---

## সূচি

- [প্রচ্ছদ](bn-Home.md)
- [ইনস্টলেশন](bn-Installation.md)
- [Elevators](bn-Elevators.md)
- [রেসিপি](bn-Recipes.md)
- [Cauldrons](bn-Cauldrons.md)
- [Beacon](bn-Beacon.md)
- [কমান্ড](bn-Commands.md)
- [Migration](bn-Migration.md)
- [সংস্করণ 1.1.0](bn-Release-1.1.0.md)
- [সামঞ্জস্য](bn-Compatibility.md)
- [সাধারণ প্রশ্ন](bn-FAQ.md)

[রিপোজিটরি](https://github.com/GoldenRose01/BetterVanilla-) | [সমস্যা জানান](https://github.com/GoldenRose01/BetterVanilla-/issues)
