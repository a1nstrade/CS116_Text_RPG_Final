import java.util.Random;

public class Artificer extends Actor{
	
	private int energy;
	private Random rand = new Random();
	
	public Artificer() {
		super("Artificer", 90);
		energy = 100;
	}
	
	public int getEnergy() {
		return energy;
	}
	
	public void flameChakrams(Actor target){
		if (energy >= 40) {
			energy -= 40;
			target.takeDamage(20);
			target.applyBurn();
			int decider = rand.nextInt(4);
			if (decider == 0) {
				target.applyFlinch();
			}
		} else {
			System.out.println("Not enough energy!");
		}
	}
	
	public void meleeAttack(Actor target) {
		target.takeDamage(5);
	}
	
	public void recharge() {
		energy += 60;
		if (energy > 100) {
			energy = 100;
		}
	}
}
