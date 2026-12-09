# No Quickplay (Multiplayer) — вариант для 26.1 / 26.1.1 / 26.1.2

Этот вариант ничем не отличается от твоего исходного (принятого на Modrinth) мода по коду.
Изменено только:
- `depends.minecraft` в `fabric.mod.json`: `">=26.1 <=26.1.2"` вместо жёсткого `26.1.1`.
- `fabric_api_version` в `gradle.properties`: закреплён на `0.151.0+26.1.2` — это последняя
  стабильная сборка Fabric API, которая официально поддерживает всю линейку 26.1–26.1.2
  (на Modrinth такие версии помечены тегом `26.1.x`).

## Почему один и тот же jar должен работать на всех трёх версиях

Оба миксина трогают только:
- `net.minecraft.client.main.Main#main` (точка входа, разбор аргументов командной строки),
- `net.minecraft.client.quickplay.QuickPlayLog#log`.

Я проверил официальные changelog'и:
- **26.1.1** — релиз, на котором ты уже всё протестировал.
- **26.1.2** — вышел 9 апреля 2026 как хотфикс. Судя по официальному changelog, там правили
  только UI (тултип чекбоксов в Report Player) и эксплойт с атакой в Spectator-режиме.
  Изменений в загрузке клиента или в quickplay-логировании не упомянуто.

Честно: доказать "class Main/QuickPlayLog не менялись побайтово" я не могу — для этого
нужно декомпилировать сам джар 26.1.2, а у меня нет сетевого доступа к
piston-meta.mojang.com/maven.fabricmc.net из этого окружения, чтобы такое скачать и
собрать здесь. Но судя по чейнджлогам (это был мелкий UI/security-хотфикс), риск, что
сигнатуры этих двух методов поменялись, минимален.

## Сборка

1. Скачай официальный шаблон мода: https://fabricmc.net/develop/template/
   - Minecraft version: 26.1.1
   - Loader version: 0.19.3
   - Mappings: Mojang (официальные)
2. Из этого архива скопируй в папку шаблона (заменяя существующие файлы):
   - `gradle.properties`
   - `src/main/resources/fabric.mod.json`
   - `src/main/resources/noquickplay.mixins.json`
   - `src/client/java/com/example/noquickplay/mixin/MainMixin.java`
   - `src/client/java/com/example/noquickplay/mixin/QuickPlayLogMixin.java`
3. Открой в IntelliJ IDEA, дождись синхронизации Gradle.
4. Собери: Gradle → Tasks → build → build.
5. Готовый jar: `build/libs/noquickplay-1.0.0.jar`.

## Как проверить фикс на 26.1.2

1. Поставь jar в mods-папку инстанса с 26.1.2.
2. Зайди на сервер через quickplay (`--quickPlayMultiplayer <адрес>`).
3. Смени измерение/сервер несколько раз подряд — раньше это триггерило краш.
4. Если краш не воспроизводится — отпишись, обновлю на Modrinth поддерживаемые версии
   до `26.1.x`.

## Если сборка ругается на миксины

Если Gradle/Mixin не могут найти метод (`Critical injection failure` или похожее для
`method = "main"` / `method = "log"`) — значит в конкретном патче что-то поменялось сильнее,
чем видно по changelog. Пришли текст ошибки — поправлю сигнатуру под актуальную версию.
