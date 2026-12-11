# कमांड

भाषाएँ: [Italiano](Comandi.md) | [English](en-Commands.md) | [Español](es-Commands.md) | [简体中文](zh-Commands.md) | [हिन्दी](hi-Commands.md) | [العربية](ar-Commands.md) | [Português](pt-Commands.md) | [বাংলা](bn-Commands.md) | [Русский](ru-Commands.md) | [اردو](ur-Commands.md)

सभी `/gameset` कमांड के लिए `COMMANDS_GAMEMASTER` अनुमति चाहिए। core एक ही `/gameset` रूट दर्ज करता है; हर इंस्टॉल किया गया sub-mod अपनी शाखा जोड़ता है, इसलिए केवल इंस्टॉल किए गए sub-mods के कमांड दिखते हैं।

## व्यक्तिगत KeepInventory (`keepinventory`)

```text
/gameset player keepinventory on <खिलाड़ी>
/gameset player keepinventory off <खिलाड़ी>
```

दिए गए खिलाड़ी के लिए मृत्यु पर इन्वेंटरी और अनुभव रखने या न रखने की सेटिंग। यह सेटिंग व्यक्तिगत है, `keepInventory` gamerule से स्वतंत्र है, और खिलाड़ी के डेटा के साथ सहेजी जाती है। खिलाड़ी ऑनलाइन होना चाहिए।

## Villager ट्रेड संपादक (`villagertrade`)

```text
/gameset villagertrade
```

लगभग 16 ब्लॉक के दायरे में सबसे नज़दीकी villager का संपादक खोलता है। ऑफ़र बनाएँ, बदलें या हटाएँ: लागत वाला आइटम और मात्रा, वैकल्पिक दूसरी लागत, परिणाम, और अधिकतम उपयोग संख्या। कोई आइटम उठाकर उसके स्लॉट पर क्लिक करें: मेनू प्रकार कॉपी करता है, हाथ में रखा आइटम खर्च नहीं होता।

## पेड़ काटना (`treecut`)

```text
/gameset treecut off
/gameset treecut fell
/gameset treecut chop
```

स्नीक करते हुए कुल्हाड़ी से काटने का तरीका तय करता है: `off` (vanilla तोड़ना), `fell` (एक बार में एक लॉग, पेड़ गिरता है) या `chop` (पूरा पेड़)। यह मोड `config/bettervanilla/config.json` में सहेजा जाता है।

## वैकल्पिक सुविधाएँ (`underwatertorch`, `glisteringmelon`, `trainingdummy`)

```text
/gameset glow_torch [on|off]
/gameset glistering_melon_block [on|off]
/gameset training_dummy [on|off]
```

बिना तर्क के वर्तमान स्थिति दिखाता है। `on` या `off` से स्विच बदलता है। रेसिपी भी बदलती हैं: इसके बाद `/reload` चलाएँ (या सर्वर पुनः शुरू करें)। सभी वैकल्पिक सुविधाएँ डिफ़ॉल्ट रूप से बंद हैं।


## Sniffer खुदाई का लूट (`sniffer`)

```text
/gameset sniffer_loot [on|off]
```

चालू होने पर, रेगिस्तान या ठंडे बायोम में खुदाई करने वाला Sniffer उस बायोम का लूट पाता है। डिफ़ॉल्ट `off` है। बदलने के बाद `/reload` चलाएँ।


## अतिरिक्त रंग (`dyes`) और लकड़ी की दरांती (`farmtools`)

```text
/gameset dyes [on|off]
/gameset farmtools [on|off]
```

चार रंगों (अंबर, एक्वा, इंडिगो, मैरून) और लकड़ी की दरांती की रेसिपी खोलते हैं। डिफ़ॉल्ट `off`। बदलने के बाद `/reload` चलाएँ।

स्विच चालू होने पर मुख्य हाथ की दरांती दूसरे हाथ की दरांती को किसी लक्ष्य पर हमला करने देती है (किसी इकाई पर दायाँ-क्लिक, 12 टिक कूलडाउन)। लकड़ी की दरांती: क्षति +1, हमले की गति -2.4।

## वेनिला रंगों की रेसिपी (`recipes`)

```text
/gameset disable_cyan_pitcher_dye [on|off]
/gameset disable_orange_torchflower_dye [on|off]
```

अतिरिक्त रंगों के साथ टकराव से बचने के लिए Pitcher Plant से सियान और Torchflower से नारंगी रंग की वेनिला रेसिपी छिपाता है। डिफ़ॉल्ट `off`। बदलने के बाद `/reload` चलाएँ।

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
