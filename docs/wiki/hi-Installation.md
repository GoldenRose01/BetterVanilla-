# इंस्टॉलेशन

भाषाएँ: [Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)

## आवश्यकताएँ

- Minecraft Java **26.3**।
- Fabric Loader **0.19.5** या बाद का।
- Fabric API **0.169.0+26.3**।
- Java **25**।

## कौन-से JAR इंस्टॉल करें

हमेशा **core** इंस्टॉल करें, फिर केवल ज़रूरी sub-mods जोड़ें। sub-mods एक-दूसरे पर निर्भर नहीं हैं।

| JAR | सामग्री | ज़रूरी |
|---|---|---|
| `BetterVanilla+-core-<संस्करण>-26.3.jar` | कॉन्फ़िगरेशन और `/gameset` | हाँ |
| `BetterVanilla+-elevators-<संस्करण>-26.3.jar` | elevators | नहीं |
| `BetterVanilla+-beacon-<संस्करण>-26.3.jar` | beacon पर सुनहरा सेब | नहीं |
| `BetterVanilla+-cauldrons-<संस्करण>-26.3.jar` | cauldrons | नहीं |
| `BetterVanilla+-treecut-<संस्करण>-26.3.jar` | पेड़ काटना | नहीं |
| `BetterVanilla+-keepinventory-<संस्करण>-26.3.jar` | व्यक्तिगत keep-inventory | नहीं |
| `BetterVanilla+-villagertrade-<संस्करण>-26.3.jar` | villager ट्रेड संपादक | नहीं |
| `BetterVanilla+-underwatertorch-<संस्करण>-26.3.jar` | पानी के अंदर glow torch (वैकल्पिक, बंद) | नहीं |
| `BetterVanilla+-glisteringmelon-<संस्करण>-26.3.jar` | glistering melon block (वैकल्पिक, बंद) | नहीं |
| `BetterVanilla+-trainingdummy-<संस्करण>-26.3.jar` | training dummy (वैकल्पिक, बंद) | नहीं |
| `BetterVanilla+-sniffer-<संस्करण>-26.3.jar` | Sniffer लूट (वैकल्पिक, बंद) | नहीं |
| `BetterVanilla+-dyes-<संस्करण>-26.3.jar` | अतिरिक्त रंग (वैकल्पिक, बंद) | नहीं |
| `BetterVanilla+-farmtools-<संस्करण>-26.3.jar` | लकड़ी की दरांती (वैकल्पिक, बंद) | नहीं |
| `BetterVanilla+-recipes-<संस्करण>-26.3.jar` | वेनिला सियान/नारंगी रंग की रेसिपी (वैकल्पिक, बंद) | नहीं |

हर sub-mod को core चाहिए।

## इंस्टॉल करें

1. Minecraft 26.3 के लिए Fabric Loader इंस्टॉल करें।
2. Fabric API, core और चुने हुए sub-mods को `mods` फ़ोल्डर में कॉपी करें।
3. कोई भी 1.1.0 JAR हटा दें। core उसके साथ शुरू नहीं होता। देखें [Migration](hi-Migration.md)।
4. Fabric प्रोफ़ाइल से Minecraft शुरू करें।

## सर्वर और client

सर्वर और हर जुड़ने वाले client पर एक ही sub-mods इंस्टॉल करें। जिस sub-mod की कमी हो, उसके ब्लॉक अज्ञात ब्लॉक के रूप में दिखेंगे। कमांड और सेटिंग सर्वर पर चलती हैं; elevator के कण elevators sub-mod का client-प्रभाव हैं।

## स्रोत से बिल्ड

JDK 25 के साथ `./gradlew build` चलाएँ (Windows पर `gradlew.bat build`)। सभी मॉड्यूल के JAR `*/build/libs/` में होंगे। स्वचालित बिल्ड रिपॉज़िटरी के **Actions** टैब में मिलते हैं।

---

## सूची

- [मुखपृष्ठ](hi-Home.md)
- [इंस्टॉलेशन](hi-Installation.md)
- [Elevators](hi-Elevators.md)
- [रेसिपी](hi-Recipes.md)
- [Cauldrons](hi-Cauldrons.md)
- [Beacon](hi-Beacon.md)
- [कमांड](hi-Commands.md)
- [Migration](hi-Migration.md)
- [संस्करण 1.1.0](hi-Release-1.1.0.md)
- [संगतता](hi-Compatibility.md)
- [अक्सर पूछे जाने वाले प्रश्न](hi-FAQ.md)

[रिपॉज़िटरी](https://github.com/GoldenRose01/BetterVanilla-) | [समस्या दर्ज करें](https://github.com/GoldenRose01/BetterVanilla-/issues)
