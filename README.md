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
- **Shoot:** Deals 12 damage and consumes one bullet.
- **Kick:** Deals 5 damage without consuming ammunition.
- **Ammo Collection:** Allows ammunition to be replenished.

Commando cannot shoot without ammunition but can continue fighting using melee attacks.

### Artificer

**Status:** Planned.

Artificer specializes in elemental attacks powered by a handheld energy generator.

- Uses energy to perform elemental attacks.
- Can manually recharge the generator.
- Recharging consumes one combat turn.
- Requires energy management to use special attacks effectively.

### Mercenary

**Status:** Planned.

Mercenary is a defensive melee fighter who relies on armor durability.

- Uses melee attacks and blocking.
- Armor absorbs incoming damage.
- Armor durability decreases when absorbing damage.
- Damaged armor becomes less effective.
- Armor may recover after room clears or be repaired at HAN-D's shop.

## Enemies and NPCs

### Lemurian

**Status:** Normal attack and immediate Burn Attack implemented.

- **Starting Health:** 50 HP
- **Normal Attack:** Deals 10 damage.
- **Burn Attack:** Deals 15 immediate damage.
- **Burn Attack Limit:** 2 uses per encounter.

A separate burn status system has also been implemented in the `Actor` class.

The burn status:

- Deals 3 damage per tick.
- Lasts 3 ticks.
- Refreshes to 3 ticks when reapplied.
- Does not stack additional damage.

Connecting Lemurian's Burn Attack to the burn status and automatically processing it during combat are still in development.

Lemurian will eventually randomly choose between its available attacks.

### Other Planned Characters

- **Rock Golem:** Enemy character.
- **Colossus:** Enemy or boss character.
- **HAN-D:** Shop NPC allowing players to purchase items or services.

## Current Implemented Features

### Actor System

The `Actor` superclass provides shared character functionality:

- Character name and current health.
- Maximum health tracking.
- Damage and healing.
- Health minimum and maximum limits.
- Character survival checks.
- Burn status application and processing.

The currently implemented subclasses are `Commando` and `Lemurian`.

### Interactive Combat

The current prototype supports a playable turn-based encounter between Commando and Lemurian.

Players can:

- Choose Shoot or Kick.
- View their health and ammunition.
- View the enemy's health.
- See the current turn number.
- Receive feedback for invalid choices.
- Continue fighting until a character is defeated.

Lemurian currently responds with a normal attack after each valid player action, provided it is still alive.

### Input Validation

The combat system uses Java's `Scanner` class to read player input.

It handles:

- Invalid numeric menu choices.
- Non-numeric input.
- Shooting attempts when ammunition is empty.

Invalid choices and out-of-ammo attempts do not consume a combat turn.

### Combat Results

At the end of an encounter, the program displays:

- The winning character.
- Commando's remaining HP.
- Lemurian's remaining HP.
- Remaining ammunition.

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

### Requirements

- Java Development Kit (JDK)
- Eclipse IDE or another Java-compatible development environment

### Instructions

1. Clone or download this repository.
2. Open the Java project in Eclipse.
3. Navigate to `src/Main.java`.
4. Right-click `Main.java`.
5. Select **Run As → Java Application**.
6. Follow the combat menu in the Eclipse Console.

### Current Controls

| Input | Action |
|---|---|
| `1` | Shoot |
| `2` | Kick |

The current program runs a single Commando versus Lemurian combat encounter. Dungeon exploration, character selection, and restarting are not yet implemented.

## Object-Oriented Programming

### Inheritance

`Commando` and `Lemurian` extend the `Actor` superclass.

They inherit shared methods for managing health, taking damage, healing, and checking whether a character is alive.

### Encapsulation

Character attributes such as health and ammunition are stored using private fields.

Public methods provide controlled access to these values and handle changes to character state.

### Polymorphism

Polymorphism is a required project feature and is planned for a future development stage.

The current implementation uses inheritance and character-specific methods, but does not yet demonstrate polymorphism through shared overridden attack methods.

## Testing

The following features have been successfully tested during development:

- Actor initialization.
- Damage and healing behavior.
- Minimum and maximum health limits.
- Ammunition consumption and collection.
- Commando ranged and melee attacks.
- Lemurian normal attack.
- Burn Attack immediate damage and usage limits.
- Three-turn burn damage.
- Burn duration refreshing.
- Interactive combat encounters.
- Combat winner detection.
- Invalid input handling.
- Out-of-ammo handling.
- Turn counter behavior.

## Remaining Development Work

Major remaining objectives include:

- Complete Lemurian's burn effect integration.
- Randomize enemy attack selection.
- Implement Artificer and Mercenary.
- Create additional enemies and NPCs.
- Demonstrate polymorphism.
- Implement the `Event` class and its `happens(...)` method.
- Build dungeon room selection and exploration.
- Implement rewards, inventory, shops, and escape mechanics.
- Add encounter-clear healing.
- Implement the final Teleporter Boss.
- Add game restart and exit options.
- Complete the class diagram and final documentation.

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