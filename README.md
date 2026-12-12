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
