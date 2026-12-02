
public class Lemurian extends Actor {
	private int burnUses;

	public Lemurian() {
		
	super("Lemurian", 50);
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
}
