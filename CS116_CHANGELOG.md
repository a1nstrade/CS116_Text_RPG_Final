# Changelog

All notable changes to the CS-116 Text-Based RPG project are documented here.

This changelog tracks implemented features, improvements, fixes, and testing milestones.

## [Unreleased] — Character Combat

### Added

* Artificer with Flame Chakrams, five damage melee, and energy recharge.
* Mercenary with armor, Slash, Block, and Focused Strike. The strike costs 15 armor to charge and deals 28 damage on his next turn.
* Single use flinch tracking in `Actor` and three standalone combat runners.

### Changed

* Increased Commando’s shot damage from 12 to 15.
* Connected Lemurian’s Burn Attack to the burn effect and randomized its counterattacks while burn uses remain.
* Applied burn before the affected actor acts. A lethal tick prevents its action, and flinch skips an attack after the tick.
* Moved the Commando encounter from `Main.java` to `CommandoTesting.java`. `Main.java` is a stub for the shared game.

### Tested

* Burn and flinch timing, rejected input, and the fallback after Lemurian spends its burn uses.
* Artificer’s cast cost, burn, flinch chance, recharge cap, and full encounter.
* Mercenary’s damage override through an `Actor` reference, armor wear, Block, and one release per Focused Strike charge.
* Mercenary’s standalone encounter with automatic release on the following turn.

## Earlier Prototype

### Added

**Actor System**
- Created the `Actor` superclass.
- Added character name, health, and maximum-health attributes.
- Implemented constructors for character initialization.
- Added `isAlive()`, `getHealth()`, and `getName()`.
- Implemented damage and healing functionality.
- Added burn status tracking with `burnTimer`.
- Implemented `applyBurn()` to start or refresh a burn.
- Implemented `processBurn()` to apply 3 damage per tick over 3 ticks.

**Commando**
- Created the `Commando` subclass.
- Set starting health to 110 HP and ammunition to 20.
- Implemented ranged attacks dealing 12 damage per bullet.
- Implemented melee attacks dealing 5 damage.
- Added ammunition consumption and collection methods.
- Added ammunition getter functionality.

**Lemurian**
- Created the `Lemurian` subclass.
- Set starting health to 50 HP.
- Implemented normal attacks dealing 10 damage.
- Added `burnUses`, initialized to 2.
- Implemented Burn Attack dealing 15 immediate damage.
- Added Burn Attack usage limits and getter functionality.

**Interactive Combat**
- Created a combat prototype in `Main.java`.
- Implemented a `while` loop for encounter progression.
- Added player-controlled Shoot and Kick actions.
- Added keyboard input using `Scanner`.
- Added combat turn numbering.
- Added live character health and ammunition displays.
- Added winner detection and final combat statistics.

### Improved
- Prevented health from falling below zero.
- Prevented healing beyond maximum health.
- Ignored negative damage and healing amounts.
- Prevented ammunition from dropping below zero through shooting.
- Prevented invalid choices from consuming turns.
- Prevented shooting with no ammunition from consuming turns.
- Prevented defeated enemies from counterattacking.
- Added readable error messages for invalid actions.
- Added input validation for non-numeric entries.

### Tested
- Actor initialization and health management.
- Damage and healing boundaries.
- Commando ranged and melee damage.
- Ammunition consumption and collection.
- Lemurian normal attacks.
- Burn Attack immediate damage and usage limits.
- Three-tick burn duration.
- Burn duration refreshing.
- Combat loop and winner determination.
- Combat turn counting.
- Invalid numeric and non-numeric input.
- Out-of-ammo behavior.

### Current Limitations

Character selection, the shared game loop, room events, dungeon endings, and restart are pending. Four of the required five `Actor` subclasses exist.

## Changelog Guidelines

Use the following categories for future updates:

- **Added:** New features, classes, methods, and mechanics.
- **Changed:** Modifications to existing behavior.
- **Fixed:** Corrections to bugs or unexpected behavior.
- **Tested:** Features verified through successful tests.
- **Removed:** Features or code intentionally removed.

Only document changes that have actually been implemented.

Gameplay ideas and future plans belong in `NOTES.md` and `TODO.md`.

---

**Project Status:** In Development  
**Course:** CS-116 — Fall 2026
