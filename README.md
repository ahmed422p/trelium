# Trelium

Trelium is an independent Fabric performance mod for Minecraft 1.21.8.

## Build

Java 21 is required.

```bash
./gradlew build
```

The built jar will be in `build/libs/`.

## Configuration

The client creates `config/trelium.json` on first launch.

Trelium uses conservative defaults for Intel graphics and 32-bit or limited
CPU environments. It avoids hardware-specific GPU assumptions and does not
require RTX, DLSS, or modern instruction-set extensions.

Press **O** in-game to open Trelium Video Settings. The fog-removal setting is
saved to the configuration file and can also be edited as `removeFog`.
Trelium displays its purple renderer label in the F3 debug screen.
