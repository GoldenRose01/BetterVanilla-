# 1.1.0 JAR থেকে core ও sub-mod-এ মাইগ্রেশন

ভাষা: [Italiano](Migrazione.md) | [English](en-Migration.md) | [Español](es-Migration.md) | [简体中文](zh-Migration.md) | [हिन्दी](hi-Migration.md) | [العربية](ar-Migration.md) | [Português](pt-Migration.md) | [বাংলা](bn-Migration.md) | [Русский](ru-Migration.md) | [اردو](ur-Migration.md)

BetterVanilla+ 2.0 আর একটি JAR নয়। **core** একা চালু হয় এবং কনফিগারেশন ও `/gameset` ধারণ করে। প্রতিটি ফিচার একটি **sub-mod**, যার জন্য core প্রয়োজন।

## ওয়ার্ল্ডের জন্য যা একই থাকে

- **ব্লক ও আইটেম ID।** elevators `elevators:<ধরন>_elevator` ID এবং `elevators:elevators` creative ট্যাব ধরে রাখে। 1.1.0 JAR দিয়ে সংরক্ষিত ওয়ার্ল্ড নতুন elevators sub-mod দিয়ে খোলে।
- **কনফিগারেশন।** ফাইলটি `config/bettervanilla/config.json`-এ একই কী নিয়ে থাকে। যে sub-mod ইনস্টল করা নেই তার কী সংরক্ষিত থাকে।
- **ব্যক্তিগত KeepInventory।** খেলোয়াড় ডেটার কী `BetterVanillaKeepInventory` একই থাকে।
- **কমান্ড।** `/gameset player keepinventory`, `/gameset villagertrade` ও `/gameset treecut` আগের মতোই কাজ করে।

## JAR মেশাবেন না

core `breaks: elevators` ঘোষণা করে। `mods`-এ 1.1.0 JAR ও core দুটোই থাকলে Fabric গেম চালু করে না এবং অসামঞ্জস্যতার বার্তা দেখায়। core ইনস্টল করার আগে 1.1.0 JAR সরিয়ে ফেলুন।

## প্রক্রিয়া

1. গেম বা সার্ভার বন্ধ করে ওয়ার্ল্ড ফোল্ডার ও `config/`-এর ব্যাকআপ নিন।
2. `mods/` থেকে `BetterVanilla+-1.1.0-26.3.jar` (বা 26.4 snapshot JAR) সরান।
3. Fabric API ও **core** (`BetterVanilla+-core-2.0.0-alpha.1-26.4.jar`) ইনস্টল করুন।
4. ওয়ার্ল্ডের জন্য প্রয়োজনীয় sub-mod ইনস্টল করুন। **elevator ব্লক আছে এমন ওয়ার্ল্ড খুলতে `elevators` sub-mod ইনস্টল করুন**; না হলে সেই ব্লকগুলো অনুপস্থিত দেখাবে।
5. একইভাবে, glow torch, glistering melon বা training dummy থাকা ওয়ার্ল্ডের (সক্রিয় থাকলে) জন্য সংশ্লিষ্ট sub-mod লাগবে।
6. গেম চালু করে লগে registry ত্রুটি আছে কিনা দেখুন।

## Client ও সার্ভার

সার্ভার ও প্রতিটি client-এ একই sub-mod থাকতে হবে। elevators sub-mod ছাড়া client-এ elevator অজানা ব্লক হিসেবে দেখাবে।

## যাচাই

ওয়ার্ল্ড আপডেট পরীক্ষা `docs/FEATURE_STATUS.md`-এ বর্ণিত। প্রকৃত ওয়ার্ল্ডের কপিতে চালানোর আগে এই আপডেটকে সমর্থিত ধরবেন না।
