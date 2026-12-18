# Reacharound placement

Bridging in vanilla goes: look down at the side of the block under your feet, place, look back up, step forward, look down again. The block you want is never in doubt; the looking is ceremony.

With this on, standing at an edge with blocks in hand and looking ahead places the next block out in front of you. An outline shows where it will land before you click.

It only ever fires on a click vanilla would spend on nothing: the crosshair has to be on empty air, the destination has to be replaceable, and there has to be a real block to place against. Aim at anything and the reacharound is not consulted. Neither is it consulted when either hand holds something with a use of its own: a bow, food, an ender pearl. Vanilla tries both hands on a click, so a block in one of them never jumps the queue ahead of the other.

`vertical` does the same thing overhead: look well up and it extends the ceiling above you instead of the floor below. Off by default, since it is the more surprising of the two.

Standing on a top slab or an upside-down stair, the next one lands in the top half too, so a bridge of slabs stays level instead of dropping half a block a step. When the block would land but the server would refuse it (a mob standing in the space, a torch with no wall), the outline turns `blockedColor` and the click does nothing, rather than the outline vanishing and leaving you to wonder. Where the block would land somewhere other than the outline says (scaffolding climbs to the top of its own stack rather than sitting beside it), there is no reacharound at all, because an outline that lies is worse than no outline.

There is a key to switch the whole thing off and on, unbound until you bind it, for the build where every click near an edge is a block you did not mean to place. It flips `enabled` in the file and says which way it went over the hotbar.
