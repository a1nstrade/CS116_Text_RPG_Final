# Project TODO & Development Phases

**Course:** CS-116 — Fall 2026  
**Due:** December 6, 2026  
**Goal:** Build a playable text-based Java RPG dungeon game.

Check off tasks only after they are working. The phases are a suggested workflow; the requirements are based on the assignment.

**Checklist Key:**
- `[x]` Completed
- `[/]` In progress / partially completed
- `[ ]` Not started

## Phase 1 — Planning & Design

**Objective:** Decide how the game works and how its classes fit together.

- [x] Choose the dungeon theme and overall game concept.
- [x] Define the win condition.
- [x] Define the loss condition.
- [x] Plan at least three playable character types.
- [x] Plan at least five total `Actor` subclasses.
- [/] Plan dungeon room choices and event types.
- [ ] Sketch a class diagram.

**Done when:** The main game rules and class relationships are clear.

## Phase 2 — Character System

**Objective:** Build and test the character hierarchy.

- [x] Create an `Actor` superclass.
- [x] Add `String name`.
- [x] Add health and maximum-health attributes.
- [x] Add shared character methods.
- [/] Create at least five subclasses of `Actor` (four implemented: Commando, Artificer, Mercenary, and Lemurian).
- [/] Make at least three subclasses selectable by the player (three implemented, selection pending).
- [x] Give some subclasses unique attributes.
- [x] Give some subclasses unique methods.
- [x] Demonstrate polymorphism through overridden shared methods.
- [x] Test current character behaviors in standalone fights.

### Actor Superclass

- [x] Create constructor to initialize name and starting health.
- [x] Implement `isAlive()`.
- [x] Implement `takeDamage()` with a minimum of 0 HP.
- [x] Implement `heal()` with a maximum-health limit.
- [x] Prevent negative damage and healing amounts.
- [x] Implement `getHealth()` and `getName()`.
- [x] Add `burnTimer`.
- [x] Implement `applyBurn()` to set or refresh the timer to 3.
- [x] Implement `processBurn()` to deal 3 damage per tick.
- [x] Test damage, healing, and health limits.
- [x] Test burn duration and refreshing.
- [x] Add and test single use flinch status.
- [ ] Implement `getMaxHealth()` for percentage-based encounter healing.

### Commando

- [x] Create `Commando` subclass.
- [x] Set starting health to 110 HP.
- [x] Set starting ammunition to 20.
- [x] Implement `getAmmo()`.
- [x] Implement `shoot()` dealing 15 damage per bullet.
- [x] Implement `meleeAttack()` dealing 5 damage.
- [x] Implement `collectAmmo()`.
- [x] Prevent ammunition from dropping below zero.
- [x] Test ranged and melee attacks.
- [x] Test ammunition consumption and collection.
- [ ] Connect ammunition collection to dungeon rewards.

### Artificer

- [x] Plan elemental attacks and generator energy.
- [x] Decide on manual recharging that consumes a turn.
- [x] Create `Artificer.java`.
- [x] Implement energy tracking.
- [x] Implement Flame Chakrams with burn and 25% flinch, plus melee.
- [x] Implement generator recharging.
- [x] Test Artificer's combat mechanics.

### Mercenary

- [x] Plan armor durability and defensive combat.
- [x] Plan armor recovery through room clears and HAN-D repairs.
- [x] Create `Mercenary.java`.
- [x] Implement armor durability.
- [x] Implement damage reduction.
- [x] Implement `slash()` and `block()`.
- [x] Implement and test Focused Strike charging, armor cost, and automatic release.
- [ ] Implement armor recovery and repairs.
- [x] Test Mercenary's combat mechanics.

### Lemurian

- [x] Create `Lemurian` subclass.
- [x] Set starting health to 50 HP.
- [x] Implement normal attack dealing 10 damage.
- [x] Add `burnUses` with 2 uses per encounter.
- [x] Implement `getBurnUses()`.
- [x] Implement `burnAttack()` dealing 15 immediate damage.
- [x] Prevent Burn Attack usage beyond the limit.
- [x] Test immediate burn damage and usage limits.
- [x] Connect `burnAttack()` to `applyBurn()`.
- [x] Process burning automatically during combat.
- [x] Implement randomized normal and burn attacks.
- [x] Test the complete burn mechanic during combat.

### Additional Characters

- [ ] Create Rock Golem subclass.
- [ ] Create Colossus subclass.
- [ ] Create HAN-D NPC subclass.
- [ ] Test additional character behaviors.

**Done when:** Character classes compile and demonstrate inheritance and polymorphism.

## Phase 3 — Event System

**Objective:** Make dungeon events work.

- [ ] Create the `Event` class.
- [ ] Add `String name`.
- [ ] Implement `void happens(...)`.
- [ ] Make events affect the player character.
- [ ] Implement random or pseudo-random event selection.
- [ ] Verify that playthroughs encounter mostly different events.
- [ ] Show event descriptions and their effects clearly.

### Planned Events and Rewards

- [x] Design automatic healing after encounter clears (15% maximum HP).
- [x] Plan reduced rewards for escaping encounters.
- [x] Plan ammunition rewards for Commando.
- [x] Plan possible armor recovery after clearing rooms.
- [x] Plan medkits and the Bungus item.
- [ ] Implement encounter-clear healing.
- [ ] Implement encounter rewards.
- [ ] Implement escape rewards.
- [ ] Implement item drops and item effects.

**Done when:** Events can occur and update game state.

## Phase 4 — Dungeon & Core Gameplay

**Objective:** Connect character choice, rooms, events, and game endings.

- [x] Create an application class with `main()`.
- [ ] Guide the player through character selection in `Main.java` (next).
- [ ] Offer multiple dungeon rooms to choose from.
- [ ] Allow room selection throughout gameplay.
- [ ] Trigger a room event after entering.
- [ ] Allow responses to dungeon events when needed.
- [ ] Continue until the player dies or finishes the dungeon.
- [/] Implement win and loss conditions (working for the combat prototype).

### Interactive Combat Prototype

- [x] Create a combat encounter between Commando and Lemurian.
- [x] Implement a combat loop using `while`.
- [x] Use `Scanner` to accept player input.
- [x] Display Shoot and Kick actions.
- [x] Execute the selected combat action.
- [x] Allow Lemurian to attack when it survives.
- [x] Prevent defeated enemies from attacking.
- [x] Display current HP

- [x] Add standalone Artificer and Mercenary fights.
- [x] Keep invalid input and unaffordable actions inside the action prompt.
- [ ] Run all three characters through a shared combat loop.

## Phase 5 — Game Completion

- [ ] Add the final encounter and dungeon results.
- [ ] Offer restart or exit after the run.

## Phase 6 — Testing

- [ ] Verify wins, losses, restart, and room event variation in the integrated game.

## Phase 7 — Submission

- [ ] Finish the UML class diagram.
- [ ] Update the README for the final game and explain polymorphism.
- [ ] Package and verify the Java project ZIP.
