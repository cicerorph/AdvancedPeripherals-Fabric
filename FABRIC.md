# Advanced Peripherals — Fabric 1.21.11 port

This branch contains a Fabric port of the upstream NeoForge mod. It targets **Minecraft 1.21.11** and CC: Tweaked **1.117.1**.

## Version matrix

| Component | Version |
| --- | --- |
| Minecraft | 1.21.11 |
| Fabric Loader | 0.20.1 |
| Fabric API | 0.141.6+1.21.11 |
| CC: Tweaked | 1.117.1 |
| Java (runtime / compile) | 21 |
| Gradle | 9.8.2 |
| Fabric Loom | 1.19.6 |

Fabric Loom 1.19.6 itself needs Java 25 to run Gradle. The mod is compiled with a Java 21 toolchain and runs on Java 21.

## Included in this port

Blocks and ComputerCraft peripherals:

- Environment Detector
- Chat Box
- Player Detector
- Block Reader
- Geo Scanner
- NBT Storage
- Peripheral Casing (decorative/crafting block)

All seven block items are registered, have 1.21.11 item definitions, block models, block states, loot tables, recipes, creative-tab entries and pickaxe tags.

The port also includes:

- Fabric lifecycle/chat/player events for the Chat Box and Player Detector event queues
- Peripheral lookup through CC: Tweaked's `PeripheralLookup`
- Safe block-entity persistence using 1.21.11's `ValueInput` / `ValueOutput` API
- Operation cooldown tracking
- The existing English (and other language) assets

## Not included yet

This is a core port, not a full feature-parity port. The following upstream features are deliberately omitted because they need additional loader-specific work or third-party Fabric mod APIs:

- ME Bridge / RS Bridge / Colony Integrator / Inventory Manager / Energy Detector
- Automata cores and turtle/pocket upgrades
- Chunky and Compass turtle upgrades
- Patchouli guide book, villager profession/trades, village structures
- Create, Mekanism, AE2, Refined Storage, MineColonies and Powah integrations

Removed content is not registered, so the remaining data pack loads cleanly without dangling registry references.

## Build

```powershell
$env:JAVA_HOME = "C:\path\to\jdk-25"
.\gradlew.bat build
```

The remapped Fabric mod jar is written to:

```
build/libs/advancedperipherals-fabric-1.21.11-0.8.2+1.21.11.jar
```

## Run in development

```powershell
$env:JAVA_HOME = "C:\path\to\jdk-25"
.\gradlew.bat runClient
# or
.\gradlew.bat runServer
```

A dedicated Fabric server was used to verify that the built jar loads, registers all six peripherals through CC: Tweaked, and saves/loads block entities.
