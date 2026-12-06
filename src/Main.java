import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final int ROOM_COUNT = 3;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            GameInput input = new GameInput(scanner);
            Random random = new Random();

            do {
                System.out.println("\n=== DUNGEON TELEPORTER ===");
                Player player = chooseCharacter(input);
                if (player == null) {
                    return;
                }

                boolean won = runDungeon(player, input, random);
                if (input.hasEnded()) {
                    return;
                }

                System.out.println(won ? "\nYou won! The teleporter has now opened!"
                        : "\nGame over. The teleporter remains sealed...");
                System.out.println(player.getName() + " | Final HP: " + player.getHealth()
                        + "/" + player.getMaxHealth() + " | " + player.resourceStatus());
                System.out.println("1. Risk another run?\n2. Exit");
            } while (input.choose(2) == 1);
        }
    }

    private static Player chooseCharacter(GameInput input) {
        System.out.println("Choose a character:");
        System.out.println("1. Commando (Ranger: ammo)\n2. Artificer (Mage: energy)\n3. Mercenary (Tank: armor)");

        // make a new character each time the player starts a run
        switch (input.choose(3)) {
            case 1:
                return new Commando();
            case 2:
                return new Artificer();
            case 3:
                return new Mercenary();
            default:
                return null;
        }
    }

    private static boolean runDungeon(Player player, GameInput input, Random random) {
        for (int room = 1; room <= ROOM_COUNT && player.isAlive(); room++) {
            System.out.println("\nRoom " + room + " of " + ROOM_COUNT
                    + " | HP: " + player.getHealth() + "/" + player.getMaxHealth()
                    + " | " + player.resourceStatus());

            // pick two different rooms so the doors never lead to the same event
            int left = random.nextInt(3);
            int right = (left + 1 + random.nextInt(2)) % 3;
            System.out.println("Choose your room:");
            System.out.println("1. " + doorHint(left));
            System.out.println("2. " + doorHint(right));

            int door = input.choose(2);
            if (door == 0) {
                return false;
            }
            roomEvent(door == 1 ? left : right).happens(player, input, random);
            if (input.hasEnded()) {
                return false;
            }
        }

        if (!player.isAlive()) {
            return false;
        }

        // the boss room comes after the three regular rooms
        Event boss = new Event("The Teleporter Gate",
                "The Colossus guards the only way out.", new Colossus());
        boss.happens(player, input, random);
        return player.isAlive() && !input.hasEnded();
    }

    private static String doorHint(int type) {
        switch (type) {
            case 0:
                return "A scaly soot-covered door";
            case 1:
                return "Stone archway";
            default:
                return "Mechanical whirs";
        }
    }

    private static Event roomEvent(int type) {
        switch (type) {
            case 0:
                return new Event("Ash Corridor", "A Lemurian steps out of the smoke and shows its fangs!",
                        new Lemurian());
            case 1:
                return new Event("The Imperfect Gallery", "A Rock Golem towers over you!",
                        new RockGolem());
            default:
                return new Event("Repair Bay", "HAN-D waves you over to a workbench!",
                        new Hand());
        }
    }
}
