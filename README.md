# ExAntiBotFillter

Cookie tanlash asosidagi anti-bot filtr plugin.
Java 8 bytecode bilan kompilyatsiya qilingan, **Java 8 dan Java 25 gacha** istalgan JVM-da ishlaydi (Spigot/Paper 1.13+).

## Qanday ishlaydi

1. Player serverga kirgan zahoti **54 katakli menu (1/2)** ochiladi.
2. Menuda **5 ta cookie** tasodifiy katakka tushadi, qolgan kataklarda turli xil items.
3. Player har bir cookie ustiga **sichqonchaning o'ng tugmasini** bossin (right-click).
4. Hammasini topgach: chatga `Siz bot emasligingiz tasdiqlandi!` yoziladi.
5. Verifikatsiya tugagunicha:
   - `/server` va boshqa komandalar bloklanadi
   - Chat bloklanadi
   - Harakat bloklanadi (faqat aylanish mumkin)
   - Item tashlash, blok urish bloklanadi
   - Menuni yopsa qayta ochiladi
6. Xato item tanlasa yoki cookieni left-click qilsa: menu **(2/2)** bilan qayta yaratiladi.
7. Ikkinchi marta xato qilsa: **kick**.
8. 60 soniya ichida tugatmasa: **kick**.
9. `exantibot.bypass` permission bo'lgan o'yinchilar (default: op) verifikatsiyani o'tkazib yuboradi.

## Server kerakli versiya

- Spigot/Paper **1.13+** (Bukkit API 1.13 bilan kompilyatsiya qilingan)
- Java **8 - 25** (52-versiya bytecode)

## Kompilyatsiya

```bash
./build.sh
```

`dist/ExAntiBotFillter-1.0.0.jar` faylini server `plugins/` papkasiga tashlang va serverni qayta ishga tushiring.

## Loyiha tuzilishi

```
ds/
├── build.sh                    # javac + jar bilan build qiladigan skript
├── pom.xml                     # Maven (internet bo'lsa ishlaydi)
├── stubs/                      # Bukkit/Spigot API stub-lar (faqat compile-time)
│   └── org/bukkit/...
└── src/main/
    ├── java/uz/exantibot/
    │   ├── ExAntiBotFillter.java
    │   ├── manager/
    │   │   ├── VerificationManager.java
    │   │   └── VerificationSession.java
    │   ├── menu/
    │   │   └── MenuFactory.java
    │   └── listener/
    │       ├── PlayerJoinListener.java
    │       ├── PlayerQuitListener.java
    │       ├── InventoryClickListener.java
    │       ├── InventoryCloseListener.java
    │       ├── PlayerMoveListener.java
    │       ├── AsyncPlayerChatListener.java
    │       ├── PlayerCommandPreprocessListener.java
    │       ├── PlayerInteractListener.java
    │       └── PlayerDropItemListener.java
    └── resources/
        └── plugin.yml
```

## Sozlamalar

Bu versiyada qattiq kodlangan qiymatlar:
- **Cookie soni**: 5
- **Menu hajmi**: 54 (double chest)
- **Vaqt limit**: 60 soniya
- **Imkonlar soni**: 2 (1/2 va 2/2)

Kerak bo'lsa `MenuFactory.COOKIE_COUNT`, `MenuFactory.MENU_SIZE`,
`VerificationManager.TIMEOUT_SECONDS` qiymatlarini o'zgartiring va qayta build qiling.
