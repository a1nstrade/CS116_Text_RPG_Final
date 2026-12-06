import java.util.Random;

public class Colossus extends Enemy {
    public Colossus() {
        super("Colossus", 80);
    }

    @Override
    public void takeTurn(Player player, Random random) {
        // the stomp comes up one time out of three
        if (random.nextInt(3) == 0) {
            System.out.println("Colossus stomps the floor!");
            player.takeDamage(25);
        } else {
            System.out.println("Colossus sweeps the floor with an arm.");
            player.takeDamage(15);
        }
    }
}
