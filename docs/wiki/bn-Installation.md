# ইনস্টলেশন

ভাষা: [Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)

## প্রয়োজনীয়তা

- Minecraft Java **26.3**।
- Fabric Loader **0.19.5** বা নতুন।
- Fabric API **0.169.0+26.3**।
- Java **25**।

## কোন JAR ইনস্টল করবেন

সবসময় **core** ইনস্টল করুন, তারপর শুধু প্রয়োজনীয় sub-mod যোগ করুন। sub-mod-গুলো একে অপরের উপর নির্ভরশীল নয়।

| JAR | বিষয়বস্তু | আবশ্যক |
|---|---|---|
| `BetterVanilla+-core-<সংস্করণ>-26.3.jar` | কনফিগারেশন ও `/gameset` | হ্যাঁ |
| `BetterVanilla+-elevators-<সংস্করণ>-26.3.jar` | elevators | না |
| `BetterVanilla+-beacon-<সংস্করণ>-26.3.jar` | beacon-এ সোনার আপেল | না |
| `BetterVanilla+-cauldrons-<সংস্করণ>-26.3.jar` | cauldrons | না |
| `BetterVanilla+-treecut-<সংস্করণ>-26.3.jar` | গাছ কাটা | না |
| `BetterVanilla+-keepinventory-<সংস্করণ>-26.3.jar` | ব্যক্তিগত keep-inventory | না |
| `BetterVanilla+-villagertrade-<সংস্করণ>-26.3.jar` | villager ট্রেড সম্পাদক | না |
| `BetterVanilla+-underwatertorch-<সংস্করণ>-26.3.jar` | পানির নিচের glow torch (ঐচ্ছিক, বন্ধ) | না |
| `BetterVanilla+-glisteringmelon-<সংস্করণ>-26.3.jar` | glistering melon block (ঐচ্ছিক, বন্ধ) | না |
| `BetterVanilla+-trainingdummy-<সংস্করণ>-26.3.jar` | training dummy (ঐচ্ছিক, বন্ধ) | না |
| `BetterVanilla+-sniffer-<সংস্করণ>-26.3.jar` | Sniffer লুট (ঐচ্ছিক, বন্ধ) | না |
| `BetterVanilla+-dyes-<সংস্করণ>-26.3.jar` | অতিরিক্ত রং (ঐচ্ছিক, বন্ধ) | না |
| `BetterVanilla+-farmtools-<সংস্করণ>-26.3.jar` | কাঠের কাস্তে (ঐচ্ছিক, বন্ধ) | না |
| `BetterVanilla+-recipes-<সংস্করণ>-26.3.jar` | ভ্যানিলা সায়ান/কমলা রঞ্জকের রেসিপি (ঐচ্ছিক, বন্ধ) | না |

প্রতিটি sub-mod-এর জন্য core প্রয়োজন।

## ইনস্টল করুন

1. Minecraft 26.3-এর জন্য Fabric Loader ইনস্টল করুন।
2. Fabric API, core এবং পছন্দের sub-mod-গুলো `mods` ফোল্ডারে কপি করুন।
3. কোনো 1.1.0 JAR সরিয়ে ফেলুন। core এর সাথে তা চলে না। দেখুন [Migration](bn-Migration.md)।
4. Fabric প্রোফাইল দিয়ে Minecraft চালু করুন।

## সার্ভার ও client

সার্ভার এবং সংযুক্ত প্রতিটি client-এ একই sub-mod ইনস্টল করুন। অনুপস্থিত sub-mod-এর ব্লক অজানা ব্লক হিসেবে দেখাবে। কমান্ড ও সেটিংস সার্ভারে চলে; elevator-এর কণা হলো elevators sub-mod-এর client-প্রভাব।

## সোর্স থেকে বিল্ড

JDK 25 দিয়ে `./gradlew build` চালান (Windows-এ `gradlew.bat build`)। সব মডিউলের JAR `*/build/libs/`-এ থাকে। স্বয়ংক্রিয় বিল্ড রিপোজিটরির **Actions** ট্যাবে পাওয়া যায়।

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
