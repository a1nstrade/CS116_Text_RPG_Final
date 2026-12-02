import java.util.Scanner;
import java.util.Random;

public class MercenaryTesting {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        Mercenary player = new Mercenary();
        Lemurian enemy = new Lemurian();
        int turn = 1;

        while (player.isAlive() && enemy.isAlive()) {
            player.processBurn();

            if (!player.isAlive()) {
                break;
            }

            System.out.println("\n[Turn: " + turn + "]________________________________"
                    + "\nMercenary HP: " + player.getHealth()
                    + "\nLemurian HP: " + enemy.getHealth()
                    + "\nArmor: " + player.getArmorDurability() + "/100"
                    + "\n________________________________");

            if (player.releaseFocStrike(enemy)) {
                System.out.println("Mercenary releases Focused Strike!"
                        + " Lemurian HP: " + enemy.getHealth());
            } else {
                while (true) {
                    System.out.println("What will you do?"
                            + "\n1. Slash"
                            + "\n2. Block"
                            + "\n3. Charge Focused Strike (15 armor)");

                    if (!input.hasNext()) {
                        return;
                    }

                    if (!input.hasNextInt()) {
                        System.out.println("Please enter a number!");
                        input.next();
                        continue;
                    }

                    int choice = input.nextInt();

                    if (choice == 1) {
                        player.slash(enemy);
                    } else if (choice == 2) {
                        player.block();
                        System.out.println("Mercenary prepares to block!");
                    } else if (choice == 3) {
                        if (!player.chargeFocusedStrike()) {
                            System.out.println("Not enough armor to charge!");
                            continue;
                        }
                        System.out.println("Mercenary begins charging Focused Strike!");
                    } else {
                        System.out.println("Please choose a valid option.");
                        continue;
                    }

                    break;
                }
            }

            if (enemy.isAlive()) {
                enemy.processBurn();
            }

            if (enemy.isAlive()) {
                if (enemy.consumeFlinch()) {
                    System.out.println("Lemurian flinched!");
                } else if (rand.nextInt(2) == 1 && enemy.getBurnUses() > 0) {
                    enemy.burnAttack(player);
                } else {
                    enemy.attack(player);
                }
            }

            turn++;
        }

        System.out.println(player.isAlive() ? "Mercenary Wins!" : "Lemurian Wins!");
        System.out.println("Mercenary HP: " + player.getHealth()
                + " // Lemurian HP: " + enemy.getHealth()
                + " // Armor: " + player.getArmorDurability() + "/100");
    }
}