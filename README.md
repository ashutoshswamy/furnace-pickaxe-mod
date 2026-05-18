# Furnace Pickaxe

Furnace Pickaxe is a Minecraft Forge mod for Minecraft 1.20.1 that adds a pickaxe with auto-smelting behavior. When enabled, mined drops can be processed through furnace recipes instead of dropping in their raw form.

## Features

- Adds the Furnace Pickaxe item
- Auto-smelts mined drops using furnace recipes
- Includes a common config for adjusting behavior

## Requirements

- Java 17
- Minecraft Forge 47.x
- Minecraft 1.20.1

## Build

Use the Gradle wrapper from the project root:

```powershell
.\gradlew.bat build
```

The compiled mod jar is placed in `build/libs/`.

## Run In Development

To launch the Forge dev client:

```powershell
.\gradlew.bat runClient
```

## Project Layout

- `src/main/java` - mod source code
- `src/main/resources` - item models, textures, language files, loot modifiers, recipes, and mod metadata
- `assets/` - source images used to populate the resource pack files in `src/main/resources`

## Author

Ashutosh Swamy
