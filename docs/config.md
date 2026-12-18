# Config file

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
