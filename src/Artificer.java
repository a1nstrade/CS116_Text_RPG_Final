import java.util.Random;

public class Artificer extends Player{
	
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
			// only one of the four rolls makes the target flinch
			int decider = rand.nextInt(4);
			if (decider == 0) {
				target.applyFlinch();
			}
		} else {
			System.out.println("Not enough elemental samples!");
		}
	}
	
	public void meleeAttack(Actor target) {
		target.takeDamage(5);
	}
	
	public void recharge() {
		energy += 60;
		// keep the device from charging past 100 samples
		if (energy > 100) {
			energy = 100;
		}
	}

    @Override
    public String resourceStatus() {
        return "Elemental samples: " + energy + "/100";
    }

    @Override
    public void showActions() {
        System.out.println("1. Flame Chakrams (40 elemental samples)\n2. Melee\n3. Recharge");
    }

    @Override
    public int actionCount() {
        return 3;
    }

    @Override
    public boolean act(int choice, Enemy enemy) {
        if (choice == 1) {
            if (energy < 40) {
                System.out.println("Not enough elemental samples! Choose something else.");
                return false;
            }
            flameChakrams(enemy);
        } else if (choice == 2) {
            meleeAttack(enemy);
        } else {
            recharge();
            System.out.println(resourceStatus());
        }
        return true;
    }

    @Override
    public void resupply() {
        recharge();
        System.out.println("Device 4 recharged! " + resourceStatus());
    }
}
