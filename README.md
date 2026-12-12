# Tutorial Mod

A Minecraft 26.3 Fabric tutorial mod featuring custom fluorite materials, ores,
blocks, a chisel, and a magical block. This project follows Kaupenjoe's Fabric
modding tutorial series.

## Features

- Fluorite and raw fluorite items
- Fluorite blocks and bricks
- Fluorite ore variants for the Overworld, Deepslate, Nether, and End
- Smelting, blasting, crafting, and stonecutting recipes for fluorite materials
- A new food item
- Custom tools, weapons and armor
- A custom **Chisel** that converts supported blocks into bricks
- A **Magic Block** that:
  - Applies the Glowing effect to players
  - Converts dropped Fluorite or Iron Ingots into Diamonds
  - Produces particles and a resonating sound

## Requirements

- Java 25
- Minecraft 26.3
- Fabric Loader 0.20.1 or newer
- Fabric API 0.167.0+26.3 or newer

## Building

```bash
./gradlew build
```

The compiled mod JAR will be generated in `build/libs/`.

## Running

```bash
./gradlew runClient
```

## Generating Mod Resources

```bash
./gradlew runDatagen
```

Generated assets and data are written to `src/main/generated/`.

## License

Licensed under [CC0-1.0](LICENSE.md). The project, including its tutorial code
and assets, may be used freely.
