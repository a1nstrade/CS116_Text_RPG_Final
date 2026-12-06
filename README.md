# Dungeon Teleporter

CS 116 | Fall 2026 | Ian Estrada

Dungeon Teleporter is a text only Java RPG based off an indie franchise called Risk of Rain. You can choose between Commando, Artificer, or Mercenary, then pick a door at each of three dungeon depths. The offered rooms change from run to run. Defeat the teleporter boss Colossus to unlock the teleporter and win! If you reach zero HP, the run ends. Either result offers a restart or exit.

## Run in Eclipse

1. Extract the project ZIP.
2. Choose **File → Import → General → Existing Projects into Workspace**. Select the extracted folder containing `.project`. If a project with the same name is already open, use a separate workspace to import this copy.
3. Expand `src`, right click `Main.java`, and select **Run As → Java Application**.
4. Enter the number beside each choice in the Console.

The archive also includes `CommandoTesting.java`, `ArtificerTesting.java`, and `MercenaryTesting.java`. Each runs a standalone fight against Lemurian. Run `Main.java` for the full dungeon.

## Characters and combat

| Character | Starting stats | Actions |
| --- | --- | --- |
| Commando | 110 HP, 20 ammo | Shoot deals 15 damage and spends 1 ammo. Kick deals 5 damage. |
| Artificer | 90 HP, 100 elemental samples | Flame Chakrams spends 40 samples, hits for 20, burns the enemy, and has a 25% chance to flinch it. Melee deals 5. Recharge restores up to 60 samples and uses a turn. |
| Mercenary | 125 HP, 100 armor | Slash deals 12. Block halves the damage that gets through armor on the next positive hit. Focused Strike spends 15 armor to charge and deals 28 damage automatically on his next turn. |

A Lemurian can burn the player. A character with the "Burning" effect is dealt three damage per tick for three ticks and refreshes when reapplied by the same attack. Flinching skips one enemy attack. Invalid input and unusable actions repeat the prompt without advancing combat. Winning a fight restores 15% of maximum HP, rounded down and capped at maximum HP. Temporary combat effects clear after a win and HP and resources carry into the next room.

## Optional NPC feature for extra credit explained

Every `Event` stores a `Npc`, which extends `Actor`. Four NPC types interact with the player through events: Lemurian (25 HP), Rock Golem (50 HP), HAN-D, and Colossus (80 HP).

* Lemurian lunges for 10 damage or deals 15 and applies burn. It can use Burn Attack twice per fight.
* Rock Golem can fire a beam for 8 damage or wind up a 17 damage attack for its next turn.
* HAN-D offers up to 25 HP of healing or a resupply. Commando gets 5 rounds, Artificer recharges up to 60 samples, and Mercenary repairs up to 30 armor.
* Colossus guards the Teleporter Gate. Its sweep deals 15 damage. Its stomp deals 25 damage and has a one in three chance of happening each time Colossus attacks.

## Polymorphism explained

`Main` holds the selected character in a `Player` reference. The shared combat loop calls `showActions()`, `act(...)`, and `resourceStatus()` on that reference. Java selects the appropriate implementation from Commando, Artificer, or Mercenary at runtime. Likewise, `Event` calls `interact(...)` through a `Npc` reference, dispatching either to combat or to HAN-D's service. During combat, the shared loop calls `takeTurn(...)` through an `Enemy` reference. Mercenary also overrides `takeDamage(int)` so incoming attacks use his armor and Block before applying the remaining damage through `Actor`.