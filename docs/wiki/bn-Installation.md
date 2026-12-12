# ইনস্টলেশন

ভাষা: [Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)

## প্রয়োজনীয়তা

- Minecraft Java **26.4**।
- Fabric Loader **0.20.1** বা নতুন।
- Fabric API **0.169.3+26.4**।
- Java **25**।

## কোন JAR ইনস্টল করবেন

BetterVanilla+ একটিমাত্র JAR: `BetterVanilla+-<সংস্করণ>-26.4.jar`। সব ফিচার এর ভেতরেই আছে। `config/bettervanilla/config.json`-এ বা `/gameset` দিয়ে প্রতিটি ফিচার চালু বা বন্ধ করুন।

| ফিচার | বিষয়বস্তু | ডিফল্ট |
|---|---|---|
| elevators | এলিভেটর | চালু |
| beacon | beacon-এ সোনার আপেল | চালু |
| cauldrons | cauldron | চালু |
| treecut | গাছ কাটা | চালু |
| keepinventory | ব্যক্তিগত keep-inventory | চালু |
| villagertrade | villager ট্রেড সম্পাদক | চালু |
| underwatertorch | পানির নিচের glow torch | বন্ধ |
| glisteringmelon | glistering melon block | বন্ধ |
| trainingdummy | training dummy | বন্ধ |
| sniffer | Sniffer-এর খনন লুট | বন্ধ |
| dyes | অতিরিক্ত রং | বন্ধ |
| farmtools | কাঠের কাস্তে | বন্ধ |
| recipes | ভ্যানিলা সায়ান ও কমলা রঞ্জকের রেসিপি, প্রতিস্থাপনযোগ্য | বন্ধ |

## ইনস্টল করুন

1. Minecraft 26.4-এর জন্য Fabric Loader ইনস্টল করুন।
2. Fabric API ও `BetterVanilla+-<সংস্করণ>-26.4.jar` `mods` ফোল্ডারে কপি করুন।
3. কোনো 1.1.0 JAR বা পুরনো বিভক্ত BetterVanilla+ JAR সরিয়ে ফেলুন। দেখুন [মাইগ্রেশন](bn-Migration.md)।
4. Fabric প্রোফাইল দিয়ে Minecraft চালু করুন এবং যে ফিচারগুলো দরকার সেগুলো চালু করুন।

## সার্ভার ও client

সার্ভার এবং সংযুক্ত প্রতিটি client-এ একই JAR ইনস্টল করুন। কমান্ড ও সেটিংস সার্ভারে চলে; elevator-এর কণা client-এর প্রভাব।

## সোর্স থেকে বিল্ড

JDK 25 দিয়ে `./gradlew build` চালান (Windows-এ `gradlew.bat build`)। JAR থাকে `core/build/libs/`-এ। স্বয়ংক্রিয় বিল্ড রিপোজিটরির **Actions** ট্যাবে পাওয়া যায়।

---

## সূচিপত্র

- [হোম](bn-Home.md)
- [ইনস্টলেশন](bn-Installation.md)
- [Elevators](Ascensori.md)
- [Recipes](Ricette.md)
- [Cauldrons](Calderoni.md)
- [Beacon বোনাস](Beacon.md)
- [Commands](bn-Commands.md)
- [মাইগ্রেশন](bn-Migration.md)
- [সংস্করণ 1.1.0](Versione-1.1.0.md)
- [সামঞ্জস্যতা](bn-Compatibility.md)
- [প্রায়শই জিজ্ঞাসিত প্রশ্ন](bn-FAQ.md)

[রিপোজিটরি](https://github.com/GoldenRose01/BetterVanilla-) | [সমস্যা জানান](https://github.com/GoldenRose01/BetterVanilla-/issues)
