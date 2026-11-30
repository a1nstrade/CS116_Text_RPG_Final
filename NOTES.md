# Development Notes

Personal development notebook for **CS-116 — Fall 2026 Text-Based RPG**.

This file records gameplay ideas, confirmed design decisions, planned mechanics, and questions that still need answers.

**Project Status:** In Development

## 1. Game Concept

### Theme and Inspiration
- Inspired by *Risk of Rain Returns*.
- Text-based dungeon exploration RPG.
- Planned use of ASCII art based on Risk of Rain Returns sprites.
- Combat involves player-controlled decisions and randomized enemy behavior.

### Main Objective
- Progress through dungeon rooms.
- Survive enemy encounters.
- Defeat **Colossus**, the planned final boss.

### Win Condition
- Defeat Colossus.

### Loss Condition
- The player's character dies before completing the dungeon.

## 2. Confirmed Gameplay Mechanics

These mechanics have been decided, but not all have been programmed.

### Turn-Based Combat
- The player chooses an action during each combat turn.
- Enemies respond after valid player actions if they are still alive.
- Invalid choices do not consume turns.
- Character-specific abilities determine available combat actions.
- Enemies should have varied behaviors rather than only using basic attacks.

### Encounter Rewards
- Successfully clearing an encounter restores **15% of the player's maximum health**.
- Percentage-based healing is rounded down.
- Healing cannot exceed maximum health.
- Other rewards may depend on the character or encounter.

### Escaping Encounters
- Players can attempt to escape combat.
- Successful escapes award half the normal encounter rewards.
- Escape success conditions have not been finalized.

### Shop Encounters
- HAN-D's shop has a planned 33% chance of appearing as an option between stages.
- Players can choose from three purchasable items.
- Purchased items are added to the player's inventory or available actions.
- Mercenary can obtain armor repairs through HAN-D.

## 3. Playable Character Designs

### Commando

**Status:** Basic mechanics implemented and tested.

**Role:** Ranged fighter with limited ammunition.

**Starting Attributes**
- Health: 110 HP
- Ammunition: 20 bullets

**Abilities**
- `shoot(Actor enemy)` — Deals 12 damage and consumes one bullet.
- `meleeAttack(Actor enemy)` — Deals 5 damage, currently displayed as Kick.
- `collectAmmo(int amount)` — Collects additional ammunition.
- `getAmmo()` — Returns current ammunition.

**Unique Mechanic**
- Ammunition is limited.
- Additional ammunition can be found through dungeon events.
- Shooting is unavailable when ammunition reaches zero.
- Kick remains available as a weaker fallback attack.
- Attempting to shoot without ammunition does not consume a turn.

**Future Work**
- Integrate ammunition drops into dungeon rewards.
- Balance damage and ammunition availability.

### Artificer

**Status:** Designed, not implemented.

**Role:** Elemental damage dealer using generator energy.

**Unique Attribute**
- `energy`

**Planned Methods**
- `castElementalAttack()`
- `recharge()`

**Unique Mechanic**
- Elemental attacks consume generator energy.
- Powerful attacks can quickly deplete energy.
- Recharging the generator consumes one turn.
- Artificer has comparatively low health and is vulnerable while recharging.

**Undecided**
- Starting health.
- Maximum energy.
- Energy costs.
- Elemental attack types and damage.
- Exact recharge amount.

### Mercenary

**Status:** Designed, not implemented.

**Role:** Defensive melee fighter using armor durability.

**Unique Attribute**
- `armor`

**Planned Methods**
- `slash()`
- `block()`

**Unique Mechanic**
- Armor absorbs or reduces incoming damage.
- Armor durability decreases when absorbing damage.
- Damage reduction becomes weaker as durability decreases.
- Eventually, damaged armor no longer provides protection.
- Armor has a small chance of recovering after clearing a dungeon room.
- Armor can also be repaired at HAN-D's shop.

**Undecided**
- Starting health.
- Maximum armor durability.
- Damage reduction calculations.
- Armor recovery chance and amount.
- Repair costs.

## 4. Enemies and NPCs

### Lemurian

**Status:** Basic attacks implemented; burn integration in progress.

**Starting Attributes**
- Health: 50 HP
- Burn Attack uses: 2 per encounter

**Normal Attack**
- Deals 10 immediate damage.

**Burn Attack**
- Deals 15 immediate damage.
- Can be used twice per encounter.
- Applies a burn lasting 3 damage ticks.
- Each tick deals 3 damage.
- Applying another burn refreshes the duration to 3 ticks.
- Burn damage does not stack.
- Burn Attack selection will be randomized.
- Once Burn Attack uses are exhausted, Lemurian can only use its normal attack.

**Implementation Notes**
- The immediate Burn Attack damage and usage limit are implemented.
- `Actor.applyBurn()` and `Actor.processBurn()` have been implemented and tested independently.
- `Lemurian.burnAttack()` still needs to apply the actual burn status.
- Burn processing still needs to be integrated into combat turns.
- Randomized attack selection has not been implemented.

### Rock Golem

**Status:** Planned.

- Non-playable enemy.
- Attributes, attacks, and special behavior are not yet designed.

### Colossus

**Status:** Planned final boss.

- Defeating Colossus is the intended win condition.
- Boss stats and attack mechanics are undecided.

### HAN-D

**Status:** Planned shop NPC.

- Offers a selection of three items.
- Purchased items can be added to inventory or available actions.
- Can provide armor repairs for Mercenary.

## 5. Items and Healing

### Medkit
- Chance to be found after encounters.
- Can be used between rooms.
- Restores health without consuming a combat turn.
- Healing amount and drop chance are undecided.

### Bungus
- Purchasable and equipable item.
- Provides passive health recovery.
- Healing amount, activation conditions, and price are undecided.

### Encounter-Clear Healing
- Restores 15% of maximum health.
- Calculated after a successful encounter clear.
- Rounded down to a whole number.
- Automatically capped at maximum health.

## 6. Dungeon and Event Design

### Planned Room Events
- Enemy combat.
- Healing encounters.
- Item rewards.
- Ammunition rewards.
- Armor recovery.
- HAN-D shop opportunities.
- Boss encounters.

### Randomness
- Dungeon events should vary between playthroughs.
- Lemurian will randomly select between normal attacks and available Burn Attacks.
- Shop opportunities have a planned 33% appearance chance.

### Questions
- How many rooms should a dungeon contain?
- How should room choices differ?
- What are the encounter reward values?
- What determines whether escaping succeeds?
- How will event difficulty scale?

## 7. Java Class Design

### Actor — Implemented

**Attributes**
- `name`
- `health`
- `maxHealth`
- `burnTimer`

**Methods**
- `isAlive()`
- `takeDamage()`
- `heal()`
- `getHealth()`
- `getName()`
- `applyBurn()`
- `processBurn()`

### Commando — Implemented
- Extends `Actor`.
- Contains unique ammunition tracking and combat methods.

### Lemurian — Partially Implemented
- Extends `Actor`.
- Contains normal and special attack methods.
- Tracks remaining Burn Attack uses.

### Event — Not Started
**Required by assignment**
- `String name`
- `void happens(...)`

### Main — Combat Prototype Implemented
- Creates Commando and Lemurian.
- Reads player input using `Scanner`.
- Controls interactive combat.
- Displays combat status and results.

### Polymorphism — Still to Implement
- Decide which methods should be shared by multiple character subclasses.
- Override shared methods to produce character-specific behavior.
- Test and document polymorphism.

## 8. Java Concepts Learned

### Classes and Objects
- Classes define character behavior and attributes.
- Objects are instances of those classes.

### Constructors
- Initialize an object's starting values.
- Use `super()` to initialize inherited character attributes.

### Inheritance
- Commando and Lemurian extend `Actor`.
- Subclasses reuse shared health functionality.

### Encapsulation
- Private attributes protect object state.
- Getter methods provide access to values.

### Methods and Parameters
- Objects can be passed as method parameters.
- One character can call another character's public methods.

### Conditions and Loops
- `if`, `else if`, and `else` control different actions.
- `while` keeps encounters running.
- `continue` restarts the loop without completing the turn.

### Scanner and Input Validation
- `Scanner` reads console input.
- `hasNextInt()` checks whether input is an integer.
- Invalid input can be discarded with `next()`.

### Status Effects
- A timer can track an effect's duration.
- Reapplying an effect can reset that timer.
- Status processing can change health each turn.

### Concepts to Learn Next
- Random number generation.
- Method overriding and polymorphism.
- Collections and inventory management.
- File input/output if needed.

## 9. Problems and Lessons

| Problem | Lesson |
|---|---|
| Confusing constructor declarations and `super()` | Parent constructors are called inside subclass constructors |
| Passing health into `isAlive()` | Instance methods can access the object's own attributes |
| Healing beyond maximum HP | Clamp health to `maxHealth` |
| Negative damage and healing | Validate amounts before changing health |
| Returning a value from a `void` method | `void` methods do not return a value |
| Resetting the turn counter | Initialize persistent counters outside repeated loops |
| Invalid combat input | Validate before reading input |
| Tracking burns independently | A single timer is sufficient for the intended refresh behavior |

## 10. Questions to Revisit

- [ ] Decide Artificer's final combat statistics.
- [ ] Decide Mercenary's armor calculations.
- [ ] Design Rock Golem behavior.
- [ ] Design Colossus boss mechanics.
- [ ] Decide escape success conditions.
- [ ] Finalize dungeon room progression.
- [ ] Determine item prices and drop rates.
- [ ] Decide how to implement polymorphism.
- [ ] Design the final UML class diagram.

## 11. Useful References

- Course assignment: `Project_2026F(1).pdf`
- [GitHub Repository](https://github.com/a1nstrade/CS116_Text_RPG_Final)

---

**Current Development Focus:** Connect Lemurian's Burn Attack to the existing burn status system, then integrate damage-over-time processing and randomized enemy attacks into combat.