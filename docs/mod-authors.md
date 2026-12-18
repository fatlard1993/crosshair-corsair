# For mod authors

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
