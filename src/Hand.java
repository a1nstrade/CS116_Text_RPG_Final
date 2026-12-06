import java.util.Random;

public class Hand extends Npc {
    public Hand() {
        super("HAN-D", 100);
    }

    @Override
    public void interact(Player player, GameInput input, Random random) {
        System.out.println("No manual is given for this robot, but it seems like he can patch you up and your gear!.");
        System.out.println("1. Restore up to 25 HP\n2. Resupply");
        int choice = input.choose(2);
        // healing and resupply are separate choices
        if (choice == 1) {
            int before = player.getHealth();
            player.heal(25);
            System.out.println("Restored " + (player.getHealth() - before) + " HP.");
        } else if (choice == 2) {
            player.resupply();
        }
    }
}
