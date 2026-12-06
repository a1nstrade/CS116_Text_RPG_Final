
public class Lemurian extends Enemy {
	private int burnUses;

	public Lemurian() {
		
	super("Lemurian", 25);
	burnUses = 2;

	}
	public int getBurnUses() {
		return burnUses;
	}
	public void burnAttack(Actor target) {
		if (burnUses > 0) {
			target.takeDamage(15);
			target.applyBurn();
			burnUses--;
		}
	}
	
	public void attack(Actor target) {
		target.takeDamage(10);
	}

    @Override
    public void takeTurn(Player player, java.util.Random random) {
        // once both burns are used up, the lemurian can only lunge
        if (burnUses > 0 && random.nextBoolean()) {
            System.out.println("Lemurian releases flames from its mouth!");
            burnAttack(player);
        } else {
            System.out.println("Lemurian lunges at you!");
            attack(player);
        }
    }
}
