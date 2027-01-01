# Modern Advancements — Minecraft 1.21.1 NeoForge backport

A backport of [Modern Advancements](https://github.com/dmystery908-jpg/Modern-Advancements-mod) for Minecraft 1.21.1 on NeoForge.

## Target environment
- Minecraft 1.21.1
- NeoForge 21.1.x
- Java 21

## Build (Windows)
1. Install a 64-bit Java 21 JDK.
2. Open a terminal in the repository folder.
3. Run:

```bat
gradlew.bat :neoforge:build
```

The built mod JAR will be in `neoforge/build/libs/`. Copy the regular JAR (not `-dev-shadow.jar`) into your Minecraft instance's `mods` folder.

This is an unofficial compatibility backport. The original mod is MIT-licensed; see [LICENSE](LICENSE).
