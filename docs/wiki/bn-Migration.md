# 1.1.0 JAR থেকে 2.0-এ মাইগ্রেশন

ভাষা: [Italiano](Migrazione.md) | [English](en-Migration.md) | [Español](es-Migration.md) | [简体中文](zh-Migration.md) | [हिन्दी](hi-Migration.md) | [العربية](ar-Migration.md) | [Português](pt-Migration.md) | [বাংলা](bn-Migration.md) | [Русский](ru-Migration.md) | [اردو](ur-Migration.md)

BetterVanilla+ 2.0 আবার একটিমাত্র JAR। সব ফিচার এর ভেতরেই আছে, এবং কনফিগারেশনে প্রতিটি আলাদাভাবে চালু বা বন্ধ করা যায়।

## ওয়ার্ল্ডের জন্য যা একই থাকে

- **ব্লক ও আইটেম ID।** elevators `elevators:<ধরন>_elevator` ID এবং `elevators:elevators` creative ট্যাব ধরে রাখে। 1.1.0 JAR দিয়ে সংরক্ষিত ওয়ার্ল্ড 2.0 JAR দিয়ে খোলে।
- **কনফিগারেশন।** ফাইলটি `config/bettervanilla/config.json`-ই থাকে, একই কী নিয়ে।
- **ব্যক্তিগত KeepInventory।** প্লেয়ার ডেটার কী `BetterVanillaKeepInventory` বদলায় না।
- **কমান্ড।** `/gameset player keepinventory`, `/gameset villagertrade` ও `/gameset treecut` আগের মতোই কাজ করে।

## JAR মেশাবেন না

`mods`-এ BetterVanilla+-এর একটিমাত্র JAR রাখুন। 1.1.0 JAR সরান, এবং বিভক্ত 2.0 JAR-ও সরান (`BetterVanilla+-core-*` বা `BetterVanilla+-<ফিচার>-*`)। এদের মod ID এক, আর দুটো থাকলে Fabric চালু হয় না।

## ধাপসমূহ

1. গেম বা সার্ভার বন্ধ করুন এবং ওয়ার্ল্ড ফোল্ডার ও `config/`-এর ব্যাকআপ নিন।
2. `mods/` থেকে 1.1.0 JAR এবং যেকোনো বিভক্ত 2.0 JAR সরান।
3. Fabric API ও `BetterVanilla+-2.0.0-rc.4-26.4.jar` ইনস্টল করুন।
4. যে ওয়ার্ল্ডে elevator ব্লক আছে, তার জন্য elevators ফিচার বন্ধ করবেন না; নাহলে সেই ব্লকগুলো না থাকতে পারে। glow torch, glistering melon ও training dummy-এর ক্ষেত্রেও একই: যে ওয়ার্ল্ড এগুলো ব্যবহার করে, সেটি খোলার আগে ফিচারগুলো চালু করুন।
5. গেম চালু করুন এবং রেজিস্ট্রি ত্রুটির জন্য লগ দেখুন।

## Client ও সার্ভার

সার্ভার ও প্রতিটি client-এ একই JAR এবং একই ফিচার সেটিংস থাকতে হবে। যে client-এ কোনো ফিচার বন্ধ, সেখানে তার ব্লক অজানা হিসেবে দেখাতে পারে।

## যাচাই

ওয়ার্ল্ড আপডেট পরীক্ষা `docs/FEATURE_STATUS.md`-এ বর্ণিত। আসল ওয়ার্ল্ডের একটি কপিতে চালানোর আগে আপগ্রেডকে সমর্থিত ধরবেন না।
