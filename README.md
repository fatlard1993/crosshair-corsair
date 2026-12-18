# Crosshair Corsair

<a href="https://fatlard1993.github.io/ender-index/mod/github/fatlard1993/crosshair-corsair"><img src="https://fatlard1993.github.io/ender-index/badge.svg" alt="Get it on ender index"></a>

The crosshair shows what a click would do, and standing at an edge, looking ahead places the next block out in front. No more looking down to bridge.

![Standing at the end of a cobblestone bridge and looking ahead into the air, an outline shows where the next block will go](screenshots/bridging.jpg)

## Reacharound placement

Bridging in vanilla goes: look down at the side of the block under your feet, place, look back up, step forward, look down again. The block you want is never in doubt; the looking is ceremony.

With this on, standing at an edge with blocks in hand and looking ahead places the next block out in front of you. An outline shows where it will land before you click.

It only ever fires on a click vanilla would spend on nothing: the crosshair has to be on empty air, the destination has to be replaceable, and there has to be a real block to place against. Aim at anything and the reacharound is not consulted. Neither is it consulted when either hand holds something with a use of its own: a bow, food, an ender pearl. Vanilla tries both hands on a click, so a block in one of them never jumps the queue ahead of the other.

`vertical` does the same thing overhead: look well up and it extends the ceiling above you instead of the floor below. Off by default, since it is the more surprising of the two.

Standing on a top slab or an upside-down stair, the next one lands in the top half too, so a bridge of slabs stays level instead of dropping half a block a step. When the block would land but the server would refuse it (a mob standing in the space, a torch with no wall), the outline turns `blockedColor` and the click does nothing, rather than the outline vanishing and leaving you to wonder. Where the block would land somewhere other than the outline says (scaffolding climbs to the top of its own stack rather than sitting beside it), there is no reacharound at all, because an outline that lies is worse than no outline.

There is a key to switch the whole thing off and on, unbound until you bind it, for the build where every click near an edge is a block you did not mean to place. It flips `enabled` in the file and says which way it went over the hotbar.

## The crosshair

The crosshair says what a click would do. Nothing under it and nothing useful in hand, and it is gone; look at a block and it is back; look at something you could use (a door, a chest, a villager, a cow with wheat in your hand), and round brackets close around it; hold the right tool for the block you are looking at and a dot sits in the middle.

What you hold changes its shape. A bow or crossbow draws a scope, a snowball a large circle, a shield brackets, a block a square, and each of those only when it means something: a block shows its square where it would actually go, a snowball its circle only with something to throw at. When the click would be a reacharound, the crosshair says so instead: a line under it for a block going at your feet, a caret for one going over your head. Every state has its own shape and every shape can be changed: nineteen to choose from, and `cross` is vanilla's own so the default look is exactly vanilla's.

The bow's `scope` is a rifle scope's drop ladder, with three marks under the centre to hold on a target further off, each wider than the last so a mob's width against them says roughly how far away it is. The marks are steps, not distances: how many blocks one is worth moves with your FOV and GUI scale.

A shield only takes the crosshair when it is the item a click would actually raise (in your main hand, or in your off hand with the main one empty), so sword-and-board still reads as the sword.

The attack indicator stays where vanilla puts it, under the same option and on vanilla's own terms, and it keeps showing while the crosshair is hidden: it is about your weapon's cooldown, not about what is under the crosshair. Spectators get vanilla's element untouched, and with F3's three-dimensional crosshair switched on this one stands down the same way vanilla's does.

Blocks a Pandorical server adds tell your client whether a click on them does anything, and the crosshair believes them, which is the one thing a client can know exactly about a block it has never seen the inside of.

## Mod items

Other mods can say what crosshair their own items should get: [Fletch Craft](https://github.com/fatlard1993/fletch-craft)'s throwing knives take the throwable circle, and [Redstone Photography](https://github.com/fatlard1993/redstone-photography)'s camera brings a viewfinder of its own. Each one gets a policy and a shape of its own, in the file under `modItems` and in the mod menu, starting from what the mod suggested. `never` hands the item back to whatever the crosshair would have shown without it. The settings stay in the file after the mod is gone, because a server's items come and go with the server.

This works on servers too. A Pandorical server mod sends its assets to your client, and the declaration travels with them, so you don't need the mod installed yourself.

## Selection box

Colour, opacity and line thickness for the block outline, or no outline at all. A blink, if you want one: the opacity swings by `blinkAlpha` `blinkSpeed` times a second. And a break animation, `breakAnimation`: as the block under the box is mined, the box can `shrink` to its centre, sink `down` into the ground, or fade with `alpha`; `none` is vanilla's fixed box. Drawing the box through walls is not offered.

Defaults reproduce vanilla exactly, so installing the mod does not change how anything looks until you ask it to. High contrast block outline, if you have it switched on, always wins: that is an accessibility setting and a cosmetic preference does not get to overrule it.

## Settings

Every setting, colours included, is also in Pandorical's mod menu, under Crosshair Corsair, where Pandorical is installed: a change there is written to the file, and a change to the file shows up there. A colour is typed as #RRGGBB, with a swatch beside it.

## Setting it up

### Installing

Client-side only, with [Fabric API](https://modrinth.com/mod/fabric-api). Nothing needs to be installed on the server. [Pandorical](https://github.com/fatlard1993/pandorical) is optional: it brings the settings page and the crosshairs a server's items declare.

### Config file

`config/crosshair-corsair.json`, written out in full whenever the file is missing anything: on first run, and again after an update that adds settings, so a new knob never stays hidden in a file you already have. It is re-read about once a second, so you can leave the game running while you tune a colour.

```json
{
  "selectionBox": {
    "enabled": true,
    "color": "#000000",
    "alpha": 102,
    "lineWidth": 0.0,
    "blinkAlpha": 0,
    "blinkSpeed": 1.0,
    "breakAnimation": "none"
  },
  "reacharound": {
    "enabled": true,
    "horizontal": true,
    "vertical": false,
    "showGhost": true,
    "ghostColor": "#FFFFFF",
    "ghostAlpha": 120,
    "blockedColor": "#FF5555"
  },
  "crosshair": {
    "enabled": true,
    "hideWhenIdle": true,
    "thirdPerson": false,
    "onBlock": true,
    "onInteractableBlock": true,
    "onEntity": true,
    "holdingTool": "always",
    "correctToolDot": true,
    "holdingMeleeWeapon": "always",
    "holdingRangedWeapon": "always",
    "holdingThrowable": "interactable",
    "holdingShield": true,
    "holdingBlock": "interactable",
    "holdingBlockInOffhand": true,
    "holdingUsableItem": "interactable",
    "usableBrackets": true,
    "overrideColor": false,
    "color": "#FFFFFF",
    "blend": true,
    "styles": {
      "regular": "cross",
      "onBlock": "cross",
      "onInteractableBlock": "cross",
      "onEntity": "cross_open",
      "holdingTool": "cross",
      "holdingMeleeWeapon": "cross",
      "holdingRangedWeapon": "scope",
      "holdingThrowable": "circle_large",
      "holdingShield": "brackets",
      "holdingBlock": "square",
      "holdingUsableItem": "cross",
      "reacharoundFloor": "line_bottom",
      "reacharoundCeiling": "caret"
    },
    "modItems": {
      "fletch_craft:throwing_knife": {
        "policy": "interactable",
        "style": "circle_large"
      }
    }
  }
}
```

The held-item policies are words, and every one of them takes all four: `always`, `targeting` (something under the crosshair), `interactable` (the item would do something to what is there), `never`. `interactable` is always the narrower of the middle two: for a tool it means the right tool for that block, not merely that a block is there. Styles are `cross`, `cross_open`, `cross_open_diagonal`, `cross_diagonal_small`, `circle`, `circle_large`, `square`, `square_large`, `diamond`, `diamond_large`, `caret`, `scope`, `dot`, `brackets`, `brackets_top`, `brackets_bottom`, `brackets_round`, `lines`, `line_bottom`. With `blend` on the crosshair inverts what is behind it, as vanilla's does; `overrideColor` paints it `color` instead.

Colours are `#RRGGBB`, and `#RGB` shorthand is taken to mean what everyone means by it. Anything else falls back to white and says so in the log rather than quietly picking a colour you did not ask for.

`lineWidth: 0` means "whatever the game would have used", which is not a constant: vanilla scales it with the window so the outline keeps the same apparent weight at any resolution. Naming a number opts out of that scaling.

Delete the file to get the defaults back.

### For mod authors

It is one file at `assets/<namespace>/crosshair_corsair/<name>.json`, with no code and no dependency on this mod:

```json
{
  "items": ["fletch_craft:flint_throwing_knife", "fletch_craft:obsidian_throwing_knife"],
  "like": "throwable",
  "style": "circle_large",
  "policy": "interactable"
}
```

`like` is the built-in item it behaves as, `throwable`, `ranged_weapon`, `melee_weapon` or `usable_item`, and it decides what `interactable` means for it. `style` and `policy` are optional and default to that item's. `style` also takes a sprite id, `namespace:path` under `textures/gui/sprites/`, for a shape the mod drew itself: white on transparent, fifteen pixels square, centre on the centre pixel. The menu names the item after the file.

### Mods that do the same job

Dynamic Crosshair changes the crosshair by what a click would do, and BedrockIfy places blocks reaching around an edge, as this does. Each is listed as a conflict in this mod's manifest, so the loader says so at startup.

### Development

Installing is in [DEVELOPMENT.md](DEVELOPMENT.md).

### License

MIT, see [LICENSE](LICENSE).
