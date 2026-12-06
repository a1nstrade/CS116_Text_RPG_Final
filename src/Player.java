public abstract class Player extends Actor {
    protected Player(String name, int health) {
        super(name, health);
    }

    public abstract String resourceStatus();
    public abstract void showActions();
    public abstract int actionCount();

    // return false to let the player pick another move
    public abstract boolean act(int choice, Enemy enemy);

    public boolean automaticAction(Enemy enemy) {
        return false;
    }

    public abstract void resupply();
}
