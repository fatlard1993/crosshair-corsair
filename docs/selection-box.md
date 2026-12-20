# Selection box

Colour, opacity and line thickness for the block outline, or no outline at all. A blink, if you want one: the opacity swings by `blinkAlpha` `blinkSpeed` times a second. And a break animation, `breakAnimation`: as the block under the box is mined, the box can `shrink` to its centre, sink `down` into the ground, or fade with `alpha`; `none` is vanilla's fixed box. Drawing the box through walls is not offered.

The box's defaults reproduce vanilla's exactly, so installing the mod does not change how it looks until you ask it to. The crosshair is another matter: its shapes, and hiding it when idle, are on from the start (see [The crosshair](crosshair.md)). High contrast block outline, if you have it switched on, always wins: that is an accessibility setting and a cosmetic preference does not get to overrule it.
