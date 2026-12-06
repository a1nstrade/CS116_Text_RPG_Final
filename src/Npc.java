import java.util.Random;

public abstract class Npc extends Actor {
    protected Npc(String name, int health) {
        super(name, health);
    }

    public abstract void interact(Player player, GameInput input, Random random);
}
