import java.util.Random;

public abstract class Enemy extends Npc {
    protected Enemy(String name, int health) {
        super(name, health);
    }

    @Override
    public void interact(Player player, GameInput input, Random random) {
        // all enemy encounters use the same fight loop
        Combat.fight(player, this, input, random);
    }

    public abstract void takeTurn(Player player, Random random);
}
