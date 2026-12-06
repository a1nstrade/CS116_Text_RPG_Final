import java.util.Random;

public class Combat {
    public static void fight(Player player, Enemy enemy, GameInput input, Random random) {
        int turn = 1;

        while (player.isAlive() && enemy.isAlive()) {
            // burn damage happens before the player gets to do anything
            tickBurn(player);
            if (!player.isAlive()) {
                break;
            }

            System.out.println("\nTurn " + turn + " | " + player.getName()
                    + " HP: " + player.getHealth() + "/" + player.getMaxHealth()
                    + " | " + enemy.getName() + " HP: " + enemy.getHealth());
            System.out.println(player.resourceStatus());

            // a charged focused strike takes the place of picking a move
            if (!player.automaticAction(enemy)) {
                boolean actionTaken = false;
                while (!actionTaken) {
                    player.showActions();
                    int choice = input.choose(player.actionCount());
                    if (choice == 0) {
                        return;
                    }
                    // keep asking if the move couldn't be used
                    actionTaken = player.act(choice, enemy);
                }
            }

            if (enemy.isAlive()) {
                // burn can finish the enemy before it gets to attack
                tickBurn(enemy);
            }
            if (enemy.isAlive()) {
                if (enemy.consumeFlinch()) {
                    System.out.println(enemy.getName() + " flinched and skipped its attack.");
                } else {
                    int before = player.getHealth();
                    enemy.takeTurn(player, random);
                    System.out.println("HP lost: " + (before - player.getHealth()));
                }
            }
            turn++;
        }

        if (player.isAlive()) {
            int before = player.getHealth();
            // heal 15 percent of max hp after winning, rounded down
            player.heal(player.getMaxHealth() * 15 / 100);
            player.clearCombatEffects();
            System.out.println("rekt " + enemy.getName() + ". Restored "
                    + (player.getHealth() - before) + " HP.");
        } else {
            System.out.println(player.getName() + " got reduced to bytes by " + enemy.getName() + ".");
        }
    }

    private static void tickBurn(Actor actor) {
        int before = actor.getHealth();
        actor.processBurn();
        if (actor.getHealth() < before) {
            System.out.println(actor.getName() + " lost "
                    + (before - actor.getHealth()) + " HP to burn.");
        }
    }
}
