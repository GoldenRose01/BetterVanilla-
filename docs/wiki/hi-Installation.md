# इंस्टॉलेशन

भाषाएँ: [Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)

## आवश्यकताएँ

- Minecraft Java **26.4**।
- Fabric Loader **0.20.1** या उसके बाद का संस्करण।
- Fabric API **0.169.3+26.4**।
- Java **25**।

## कौन सा JAR इंस्टॉल करें

BetterVanilla+ एक ही JAR है: `BetterVanilla+-<संस्करण>-26.4.jar`। सभी सुविधाएँ इसी के अंदर हैं। हर सुविधा को `config/bettervanilla/config.json` में या `/gameset` से चालू या बंद करें।

| सुविधा | सामग्री | डिफ़ॉल्ट |
|---|---|---|
| elevators | एलिवेटर | चालू |
| beacon | बीकन पर सुनहरा सेब | चालू |
| cauldrons | कढ़ाई | चालू |
| treecut | पेड़ काटना | चालू |
| keepinventory | निजी keep-inventory | चालू |
| villagertrade | गाँव वालों के व्यापार का संपादक | चालू |
| underwatertorch | पानी के नीचे चमकती मशाल | बंद |
| glisteringmelon | चमकते तरबूज़ का ब्लॉक | बंद |
| trainingdummy | प्रशिक्षण पुतला | बंद |
| sniffer | Sniffer की खुदाई का लूट | बंद |
| dyes | अतिरिक्त रंग | बंद |
| farmtools | लकड़ी की दरांती | बंद |
| recipes | वेनिला सियान और नारंगी रंग की रेसिपी, बदलने योग्य | बंद |

## इंस्टॉल करें

1. Minecraft 26.4 के लिए Fabric Loader इंस्टॉल करें।
2. Fabric API और `BetterVanilla+-<संस्करण>-26.4.jar` को `mods` फ़ोल्डर में कॉपी करें।
3. कोई भी 1.1.0 JAR या पुराना विभाजित BetterVanilla+ JAR हटाएँ। देखें [माइग्रेशन](hi-Migration.md)।
4. Fabric प्रोफ़ाइल से Minecraft शुरू करें और जो सुविधाएँ चाहिए उन्हें चालू करें।

## सर्वर और क्लाइंट

सर्वर और जुड़ने वाले हर क्लाइंट पर एक ही JAR इंस्टॉल करें। कमांड और सेटिंग्स सर्वर पर चलते हैं; एलिवेटर के कण क्लाइंट पर दिखने वाला प्रभाव हैं।

## स्रोत से बिल्ड

JDK 25 के साथ `./gradlew build` चलाएँ (Windows पर `gradlew.bat build`)। JAR `core/build/libs/` में होता है। स्वचालित बिल्ड रिपॉज़िटरी के **Actions** टैब में उपलब्ध हैं।

---

## विषय-सूची

- [होम](hi-Home.md)
- [इंस्टॉलेशन](hi-Installation.md)
- [एलिवेटर](Ascensori.md)
- [रेसिपी](Ricette.md)
- [कढ़ाई](Calderoni.md)
- [बीकन बोनस](Beacon.md)
- [कमांड](hi-Commands.md)
- [माइग्रेशन](hi-Migration.md)
- [संस्करण 1.1.0](Versione-1.1.0.md)
- [संगतता](hi-Compatibility.md)
- [अक्सर पूछे जाने वाले प्रश्न](hi-FAQ.md)

[रिपॉज़िटरी](https://github.com/GoldenRose01/BetterVanilla-) | [समस्या रिपोर्ट करें](https://github.com/GoldenRose01/BetterVanilla-/issues)
