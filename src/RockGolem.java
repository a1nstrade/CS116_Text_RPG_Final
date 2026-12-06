import java.util.Random;

public class RockGolem extends Enemy {
    private boolean windingUp;

    public RockGolem() {
        super("Rock Golem", 50);
    }

    @Override
    public void takeTurn(Player player, Random random) {
        // if it aimed last turn, the heavy hit happens now
        if (windingUp) {
            System.out.println("Rock Golem claps you between its hands!");
            player.takeDamage(17);
            windingUp = false;
        } else if (random.nextBoolean()) {
            System.out.println("Rock Golem locks its eye onto you... you feel like something is coming.");
            windingUp = true;
        } else {
            System.out.println("Rock Golem shoots a concentrated beam of light");
            player.takeDamage(8);
        }
    }
}
