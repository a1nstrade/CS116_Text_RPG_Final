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
- `shoot(Actor enemy)` — Deals 15 damage and consumes one bullet.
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

**Status:** Implemented and tested in a standalone fight.

Artificer starts with 90 HP and 100 energy. Flame Chakrams costs 40 energy, deals 20 immediate damage, applies burn, and has a 25% chance to make the target skip its next attack. Melee deals 5 damage and costs no energy. Recharge restores 60 energy up to 100 and spends a turn.

### Mercenary

**Status:** Implemented and tested in a standalone fight.

Mercenary starts with 125 HP and 100 armor. Slash deals 12 damage. Armor absorbs half the incoming damage above 50 durability, one quarter from 1 to 50, and zero at 0. The absorbed amount rounds down. Positive hits wear armor down by their original damage. Block halves the damage that gets through armor on the next positive hit. Focused Strike costs 15 armor to charge, then automatically deals 28 damage on Mercenary’s next turn if he survives.

**Future Mercenary work:** Decide the chance and amount of room clear armor recovery, and set repair costs for HAN-D’s shop. With the current damage override, burn ticks also interact with armor and can consume a queued Block.

## 4. Enemies and NPCs

### Lemurian

Lemurian starts with 50 HP. A normal attack deals 10 damage. Burn Attack deals 15 immediate damage and starts or refreshes a three tick burn, dealing 3 damage per tick. Lemurian has two Burn Attack uses per encounter. It has a 50% chance to choose Burn Attack while uses remain, then falls back to normal attacks.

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
- Lemurian’s attack choice is implemented. Randomized dungeon room events are still planned.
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
- `flinch`

**Methods**
- `isAlive()`
- `takeDamage()`
- `heal()`
- `getHealth()`
- `getName()`
- `applyBurn()`
- `processBurn()`
- `applyFlinch()`
- `consumeFlinch()`

### Commando — Implemented
- Extends `Actor`.
- Contains unique ammunition tracking and combat methods.

### Lemurian — Implemented for standalone combat
- Extends `Actor`.
- Contains normal and special attack methods.
- Tracks remaining Burn Attack uses.

### Event — Not Started
**Required by assignment**
- `String name`
- `void happens(...)`

### Application classes

The three standalone fights use the same basic turn order. Burn ticks at the start of the affected actor’s turn. A surviving Lemurian checks flinch before attacking. Invalid input or an unaffordable attack repeats the player prompt without advancing combat.

Right click one of these classes under `src/` in Eclipse and choose **Run As → Java Application**:

* `CommandoTesting.java` for Shoot and Kick.
* `ArtificerTesting.java` for Flame Chakrams, Melee, and Recharge.
* `MercenaryTesting.java` for Slash, Block, and Focused Strike.

Each runner plays one fight against Lemurian and displays the winner. `Main.java` is currently a stub. Character selection and shared combat integration are next.

### Polymorphism — Implemented and tested

Mercenary overrides `takeDamage(int)`. The test called it through an `Actor` reference and observed Mercenary’s armor reduction.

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

- [x] Set Artificer’s initial combat statistics.
- [x] Set Mercenary’s armor calculations.
- [ ] Design Rock Golem behavior.
- [ ] Design Colossus boss mechanics.
- [ ] Decide escape success conditions.
- [ ] Finalize dungeon room progression.
- [ ] Determine item prices and drop rates.
- [x] Demonstrate polymorphism with Mercenary’s damage override.
- [ ] Design the final UML class diagram.

## 11. Useful References

- Course assignment: `Project_2026F.pdf`
- [GitHub Repository](https://github.com/a1nstrade/CS116_Text_RPG_Final)

---

**Current Development Focus:** Add character selection to `Main.java`, then connect the selected character to a shared combat loop.
