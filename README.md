# CS116 Text RPG — Dungeon Game

## Project Overview

A text-based role-playing game (RPG) developed in Java for **CS-116 — Fall 2026**.

The project is inspired by *Risk of Rain Returns* and focuses on dungeon exploration, character-specific abilities, turn-based combat, randomized encounters, and resource management.

Players will choose from three playable characters, explore dungeon rooms, survive enemy encounters, collect rewards, and ultimately defeat a Teleporter Boss.

The project is designed to demonstrate Object-Oriented Programming concepts such as inheritance, encapsulation, and polymorphism.

**Project Status:** In Development  
**Due Date:** December 6, 2026

## Planned Gameplay

The completed game is intended to follow these steps:

1. Select one of three playable characters.
2. Enter the dungeon and choose which room to explore.
3. Encounter enemies, shops, items, or other events.
4. Choose actions during turn-based combat.
5. Manage character health and unique resources.
6. Collect rewards or attempt to escape encounters.
7. Progress through the dungeon.
8. Defeat the final Teleporter Boss to win.

The player loses if their main character dies before completing the dungeon.

## Playable Characters

### Commando

**Status:** Basic combat mechanics implemented and tested.

Commando is a ranged fighter who relies on limited ammunition.

- **Starting Health:** 110 HP
- **Starting Ammunition:** 20 bullets
- **Shoot:** Deals 15 damage and consumes one bullet.
- **Kick:** Deals 5 damage without consuming ammunition.
- **Ammo Collection:** Allows ammunition to be replenished.

Commando cannot shoot without ammunition but can continue fighting using melee attacks.

### Artificer

**Status:** Implemented and tested in a standalone fight.

Artificer starts with 90 HP and 100 energy. Flame Chakrams costs 40 energy, deals 20 immediate damage, applies burn, and has a 25% chance to make the target skip its next attack. Melee deals 5 damage and costs no energy. Recharge restores 60 energy up to 100 and spends a turn.

### Mercenary

**Status:** Implemented and tested in a standalone fight.

Mercenary starts with 125 HP and 100 armor. Slash deals 12 damage. Armor absorbs half the incoming damage above 50 durability, one quarter from 1 to 50, and zero at 0. The absorbed amount rounds down. Positive hits wear armor down by their original damage. Block halves the damage that gets through armor on the next positive hit. Focused Strike costs 15 armor to charge, then automatically deals 28 damage on Mercenary’s next turn if he survives.

## Enemies and NPCs

### Lemurian

Lemurian starts with 50 HP. A normal attack deals 10 damage. Burn Attack deals 15 immediate damage and starts or refreshes a three tick burn, dealing 3 damage per tick. Lemurian has two Burn Attack uses per encounter. It has a 50% chance to choose Burn Attack while uses remain, then falls back to normal attacks.

### Other Planned Characters

- **Rock Golem:** Enemy character.
- **Colossus:** Enemy or boss character.
- **HAN-D:** Shop NPC allowing players to purchase items or services.

## Current Implemented Features

`Actor` manages health, healing, burn, and flinch. Commando, Artificer, Mercenary, and Lemurian extend it. The combat prototypes support individual character abilities, input validation, randomized Lemurian attacks, and encounter results.

## Planned Gameplay Mechanics

### Encounter Rewards and Healing

Successfully clearing an encounter will automatically restore **15% of the player's maximum health**, rounded down.

Additional rewards may include ammunition, armor recovery, items, or other resources.

### Escaping Encounters

Players will be able to attempt to escape combat.

Successful escapes are planned to provide half the normal encounter rewards.

### Medkits

Medkits may be found after encounters and used between rooms to recover health without consuming a combat turn.

### Bungus

Bungus is a planned equipable item providing passive health recovery.

### HAN-D's Shop

HAN-D's shop is planned to have a **33% chance of appearing as an option** when advancing between stages.

The shop will allow players to purchase items, with armor repairs planned for Mercenary.

### Randomized Enemies and Events

The completed game will include random or pseudo-random dungeon events and more varied enemy behavior.

## How to Run the Current Prototype

The three standalone fights use the same basic turn order. Burn ticks at the start of the affected actor’s turn. A surviving Lemurian checks flinch before attacking. Invalid input or an unaffordable attack repeats the player prompt without advancing combat.

Right click one of these classes under `src/` in Eclipse and choose **Run As → Java Application**:

* `CommandoTesting.java` for Shoot and Kick.
* `ArtificerTesting.java` for Flame Chakrams, Melee, and Recharge.
* `MercenaryTesting.java` for Slash, Block, and Focused Strike.

Each runner plays one fight against Lemurian and displays the winner. `Main.java` is currently a stub. Character selection and shared combat integration are next.

## Object-Oriented Programming

### Inheritance

`Commando`, `Artificer`, `Mercenary`, and `Lemurian` extend the `Actor` superclass.

They inherit shared methods for managing health, taking damage, healing, and checking whether a character is alive.

### Encapsulation

Character attributes such as health and ammunition are stored using private fields.

Public methods provide controlled access to these values and handle changes to character state.

### Polymorphism

`Mercenary` overrides `takeDamage(int)` to apply armor and Block before calling `super.takeDamage(...)`. Attacks that receive him as an `Actor` still run his override.

## Testing

Development checks covered status effects, invalid input retries, Artificer’s energy use and recharge, Mercenary’s armor and Block, and Focused Strike’s automatic release. Each character has a separate playable combat prototype.

## Remaining Development Work

* Add character selection to `Main.java` and connect it to shared combat.
* Add at least one more `Actor` subclass to meet the five subclass minimum.
* Implement `Event`, room choices, randomized room events, the final boss, and restart or exit.
* Complete the UML diagram, update the README for the finished game, and package the Java project ZIP.

## Project Information

**Course:** CS-116  
**Semester:** Fall 2026  
**Language:** Java  
**Development Environment:** Eclipse IDE  
**Interface:** Text-based console  
**Project Type:** Team Project  
**Maximum Team Size:** 3 students

### Assignment Deliverables

1. UML class diagram — 20 points.
2. Complete Java project ZIP — 70 points, plus up to 20 extra-credit points.
3. README documentation — 10 points.

**Total:** 100 points + 20 possible extra-credit points.

---

**Development Status:** Interactive Combat Prototype — In Progress
