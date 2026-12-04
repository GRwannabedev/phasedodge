# Phase Dodge (Forge 1.20.1)

Press **R** (rebindable in Controls > Phase Dodge) to become intangible for 10 ticks.
No movement, no hunger cost. While intangible you take no damage from entities,
projectiles or explosions. Void and /kill damage still apply.

Settings: config/phasedodge-common.toml (invulnerable ticks, cooldown,
environmental damage, particles).

## Build
1. Download the Forge 1.20.1 MDK (47.x) from files.minecraftforge.net and copy its
   `gradle/` folder, `gradlew` and `gradlew.bat` into this folder.
2. Needs JDK 17.
3. Run `./gradlew build` (Windows: `gradlew build`).
4. The jar is in `build/libs/`. Put it in your pack's mods folder (client + server).
