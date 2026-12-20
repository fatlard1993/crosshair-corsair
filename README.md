# Crosshair Corsair

<a href="https://fatlard1993.github.io/ender-index/mod/github/fatlard1993/crosshair-corsair"><img src="https://fatlard1993.github.io/ender-index/badge.svg" alt="Get it on ender index"></a>

The crosshair shows what a click would do, and standing at an edge, looking ahead places the next block out in front. No more looking down to bridge.

![Standing at the end of a cobblestone bridge and looking ahead into the air, an outline shows where the next block will go](screenshots/bridging.jpg)

## Good to know

- **Reacharound placement**: standing at an edge with blocks in hand and looking ahead places the next block out in front of you. An outline shows where it will land before you click.
- It only ever fires on a click vanilla would spend on nothing, and there is a key to switch the whole thing off and on, unbound until you bind it.
- **The crosshair says what a click would do**, and what you hold changes its shape.
- **The selection box** takes a colour, opacity and line thickness, a blink and a break animation. Its defaults are vanilla's exactly, so the box looks the same until you ask it to change.
- **The crosshair and the reacharound are on from the start**, since they are what the mod is for: with nothing to aim at and nothing useful in hand the crosshair is hidden. Settings put each back the way vanilla has it.

## Settings

Every setting, colours included, is also in Pandorical's mod menu, under Crosshair Corsair, where Pandorical is installed: a change there is written to the file, and a change to the file shows up there. A colour is typed as #RRGGBB, with a swatch beside it.

## Learn more

- [Reacharound placement](docs/reacharound.md): when a reacharound fires and when it stands aside, building overhead, slabs and stairs, the blocked outline, and the key that switches it off.
- [The crosshair](docs/crosshair.md): what each shape means, the bow's scope, the shield, the attack indicator, and the crosshairs other mods' items bring.
- [Selection box](docs/selection-box.md): the block outline's colour, blink and break animation.
- [Config file](docs/config.md): `config/crosshair-corsair.json` in full, the held-item policies and styles, colours, and line width.
- [For mod authors](docs/mod-authors.md): giving your own items a crosshair with one file and no code.

## Setting it up

### Installing

Client-side only, with [Fabric API](https://modrinth.com/mod/fabric-api). Nothing needs to be installed on the server. [Pandorical](https://github.com/fatlard1993/pandorical) is optional: it brings the settings page and the crosshairs a server's items declare.

### Mods that do the same job

Dynamic Crosshair changes the crosshair by what a click would do, and BedrockIfy places blocks reaching around an edge, as this does. Each is listed as a conflict in this mod's manifest, so the loader says so at startup.

### Development

Installing is in [DEVELOPMENT.md](DEVELOPMENT.md).

### License

MIT, see [LICENSE](LICENSE).
