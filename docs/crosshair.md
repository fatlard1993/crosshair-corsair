# The crosshair

The crosshair says what a click would do. Nothing under it and nothing useful in hand, and it is gone; look at a block and it is back; look at something you could use (a door, a chest, a villager, a cow with wheat in your hand), and round brackets close around it; hold the right tool for the block you are looking at and a dot sits in the middle.

What you hold changes its shape. A bow or crossbow draws a scope, a snowball a large circle, a shield brackets, a block a square, and each of those only when it means something: a block shows its square where it would actually go, a snowball its circle only with something to throw at. When the click would be a reacharound, the crosshair says so instead: a line under it for a block going at your feet, a caret for one going over your head. Every state has its own shape and every shape can be changed: nineteen to choose from, and `cross` is vanilla's own so the default look is exactly vanilla's.

The bow's `scope` is a rifle scope's drop ladder, with three marks under the centre to hold on a target further off, each wider than the last so a mob's width against them says roughly how far away it is. The marks are steps, not distances: how many blocks one is worth moves with your FOV and GUI scale.

A shield only takes the crosshair when it is the item a click would actually raise (in your main hand, or in your off hand with the main one empty), so sword-and-board still reads as the sword.

The attack indicator stays where vanilla puts it, under the same option and on vanilla's own terms, and it keeps showing while the crosshair is hidden: it is about your weapon's cooldown, not about what is under the crosshair. Spectators get vanilla's element untouched, and with F3's three-dimensional crosshair switched on this one stands down the same way vanilla's does.

Blocks a Pandorical server adds tell your client whether a click on them does anything, and the crosshair believes them, which is the one thing a client can know exactly about a block it has never seen the inside of.

## Mod items

Other mods can say what crosshair their own items should get: [Fletch Craft](https://github.com/fatlard1993/fletch-craft)'s throwing knives take the throwable circle, and [Redstone Photography](https://github.com/fatlard1993/redstone-photography)'s camera brings a viewfinder of its own. Each one gets a policy and a shape of its own, in the file under `modItems` and in the mod menu, starting from what the mod suggested. `never` hands the item back to whatever the crosshair would have shown without it. The settings stay in the file after the mod is gone, because a server's items come and go with the server.

This works on servers too. A Pandorical server mod sends its assets to your client, and the declaration travels with them, so you don't need the mod installed yourself.
