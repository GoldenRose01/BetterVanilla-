# 1.1.0 JAR से core और sub-mods में माइग्रेशन

भाषाएँ: [Italiano](Migrazione.md) | [English](en-Migration.md) | [Español](es-Migration.md) | [简体中文](zh-Migration.md) | [हिन्दी](hi-Migration.md) | [العربية](ar-Migration.md) | [Português](pt-Migration.md) | [বাংলা](bn-Migration.md) | [Русский](ru-Migration.md) | [اردو](ur-Migration.md)

BetterVanilla+ 2.0 अब एक JAR नहीं है। **core** अकेले शुरू होता है और कॉन्फ़िगरेशन व `/gameset` रखता है। हर सुविधा एक **sub-mod** है जिसे core चाहिए।

## दुनिया (world) के लिए क्या नहीं बदलता

- **ब्लॉक और आइटम ID।** elevators `elevators:<वेरिएंट>_elevator` ID और `elevators:elevators` creative टैब रखते हैं। 1.1.0 JAR से सहेजी गई दुनिया नए elevators sub-mod के साथ खुलती है।
- **कॉन्फ़िगरेशन।** फ़ाइल `config/bettervanilla/config.json` ही रहती है, उन्हीं कुंजियों के साथ। जो sub-mods आप इंस्टॉल नहीं करते, उनकी कुंजियाँ सुरक्षित रहती हैं।
- **व्यक्तिगत KeepInventory।** खिलाड़ी डेटा की कुंजी `BetterVanillaKeepInventory` नहीं बदलती।
- **कमांड।** `/gameset player keepinventory`, `/gameset villagertrade` और `/gameset treecut` पहले की तरह काम करते हैं।

## JAR मिलाएँ नहीं

core `breaks: elevators` घोषित करता है। यदि `mods` में 1.1.0 JAR और core दोनों हैं, तो Fabric गेम शुरू नहीं करता और असंगति संदेश दिखाता है। core इंस्टॉल करने से पहले 1.1.0 JAR हटाएँ।

## प्रक्रिया

1. गेम या सर्वर बंद करें और दुनिया फ़ोल्डर व `config/` का बैकअप लें।
2. `mods/` से `BetterVanilla+-1.1.0-26.3.jar` (या 26.4 snapshot JAR) हटाएँ।
3. Fabric API और **core** (`BetterVanilla+-core-2.0.0-alpha.1-26.3.jar`) इंस्टॉल करें।
4. दुनिया के लिए ज़रूरी sub-mods इंस्टॉल करें। **elevator ब्लॉक वाली दुनिया खोलने के लिए `elevators` sub-mod इंस्टॉल करें**; उसके बिना वे ब्लॉक गायब दिखेंगे।
5. इसी तरह, glow torch, glistering melon या training dummy वाली दुनिया के लिए (सक्षम होने पर) संबंधित sub-mod चाहिए।
6. गेम शुरू करें और लॉग में registry त्रुटियाँ जाँचें।

## Client और सर्वर

सर्वर और हर client पर एक ही sub-mods होने चाहिए। elevators sub-mod के बिना client पर elevators अज्ञात ब्लॉक दिखेंगे।

## सत्यापन

दुनिया अपडेट परीक्षण `docs/FEATURE_STATUS.md` में वर्णित है। जब तक वास्तविक दुनिया की प्रति पर इसे न चलाया जाए, इस अपडेट को समर्थित न मानें।
