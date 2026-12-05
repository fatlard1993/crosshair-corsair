# Crosshair Corsair - Development Guide

For what the mod is and how it plays, see [README.md](README.md).

## Installation

Install client-side only. Nothing goes on the server, and a server never knows it is there.
Version targets live in `gradle.properties` (Minecraft, loader, Fabric API) and `fabric.mod.json`
(Java).

## Building

Pandorical is **optional at runtime and required at build time**, and the difference matters.
`PandoricalSettings` and `PandoricalBlocks` name Pandorical types directly, so javac needs its jar;
at runtime both sit behind `FabricLoader.isModLoaded` and the classes that touch it are never
loaded without it. That is why `fabric.mod.json` only suggests it and the mod genuinely runs
standalone.

So the repo does not build on its own:

```sh
git clone https://github.com/fatlard1993/pandorical ../pandorical
mc-build pandorical      # or: ./gradlew build -p ../pandorical
./gradlew build
```

The version is read from what Pandorical declares, never pinned here: Gradle never clears
`build/libs`, so after a version bump the old and new jars sit side by side and a hand-written name
keeps compiling green against a jar an old build left behind. The rule lives once, in
`../pandorical/gradle/dependent.gradle`, and every dependent in the suite applies it.

`mc-build pandorical` rebuilds this mod along with Pandorical's other dependents. It finds them by
reading each repo's `src/*/resources/fabric.mod.json` - `src/client` for a client-only mod like
this one, not just `src/main`.

## The sprites

`generate_crosshairs.py` draws the eighteen shapes into
`src/client/resources/assets/.../textures/gui/sprites/crosshair/`. Run it after changing one.

It draws eighteen and not nineteen because `CrosshairStyle.CROSS` points at vanilla's own sprite,
so a cross drawn here would ship a file nothing can load. The script checks itself against that
enum and fails if the two drift apart in either direction, and writes
`build/crosshair-contact-sheet.png` so the shapes can be looked at rather than only counted.

```sh
python3 generate_crosshairs.py
```

## Tests

`./gradlew runClientGameTest` starts a client, in a window that is not minimized, and runs the two
client gametests in `src/gametest`: `SmokeTest` loads the mod and brings up a world, which proves
every mixin target, since `"required": true` with `defaultRequire: 1` makes a stale one
(`Minecraft.startUseItem`, `MultiPlayerGameMode.destroyProgress` and `destroyBlockPos`) a crash at
launch rather than a quiet degrade; `ModItemsDeclared` has the test mod claim a stick through
`assets/crosshair-corsair-gametest/crosshair_corsair/test_stick.json` and checks the declaration is
read, written to the config file and drawn in hand. The task comes from
`../pandorical/gametest.gradle`, shared by the suite.

Neither places a block. The reacharound wants a world and a person: hold a block at the edge of a
drop, look ahead, and check the ghost lands where the block does.
