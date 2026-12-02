import java.util.Scanner;
import java.util.Random;

public class ArtificerTesting {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Artificer player = new Artificer();
        Lemurian enemy = new Lemurian();
        Random rand = new Random();
        int turn = 1;

        while (player.isAlive() && enemy.isAlive()) {
            player.processBurn();

            if (!player.isAlive()) {
                break;
            }

            System.out.println("\n[Turn: " + turn + "]________________________________"
                    + "\nArtificer HP: " + player.getHealth()
                    + "\nLemurian HP: " + enemy.getHealth()
                    + "\nEnergy: " + player.getEnergy() + "/100"
                    + "\n________________________________");

            while (true) {
                System.out.println("What will you do?: \n1. Flame Chakrams (40 energy)"
                        + "\n2. Melee \n3. Recharge");

                if (!input.hasNext()) {
                    return;
                }

                if (!input.hasNextInt()) {
                    System.out.println("\nPlease enter a number!");
                    input.next();
                    continue;
                }

                int choice = input.nextInt();

                if (choice == 1) {
                    if (player.getEnergy() < 40) {
                        System.out.println("\nNot enough energy!");
                        continue;
                    }
                    player.flameChakrams(enemy);
                } else if (choice == 2) {
                    player.meleeAttack(enemy);
                } else if (choice == 3) {
                    player.recharge();
                    System.out.println("Energy after recharge: " + player.getEnergy());
                } else {
                    System.out.println("\nPlease choose a valid option");
                    continue;
                }

                break;
            }

            if (enemy.isAlive()) {
                enemy.processBurn();
            }

            if (enemy.isAlive()) {
                if (enemy.consumeFlinch()) {
                    System.out.println("Lemurian flinched at the heat!");
                } else if (rand.nextInt(2) == 1 && enemy.getBurnUses() > 0) {
                    enemy.burnAttack(player);
                } else {
                    enemy.attack(player);
                }
            }

            turn++;
        }

        if (player.isAlive()) {
            System.out.println("Artificer Wins!");
        } else {
            System.out.println("Lemurian Wins!");
        }

        System.out.println("Artificer HP: " + player.getHealth()
                + " // Lemurian HP: " + enemy.getHealth()
                + " // Energy: " + player.getEnergy() + "/100");
    }
}