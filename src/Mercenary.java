
public class Mercenary extends Player {
	
	private int armor;
	private boolean blocking;
	private boolean chargingStrike;

	public Mercenary() {
		super("Mercenary", 125);
		armor = 100;
	}
	
	public int getArmorDurability() {
		return armor;
	}
	
	public void slash(Actor target) {
		target.takeDamage(12);
	}
	
	public boolean chargeFocusedStrike() {
		if (chargingStrike || armor < 15) {
			return false;
		} 
		
		// pay for focused strike when charging, before it lands
		armor -= 15;
		chargingStrike = true;
		return true;
	}
	
	public boolean releaseFocStrike(Actor target) {
		if (chargingStrike == false) {
			return false;
		}
		// clear the charge so the strike only goes off once
		chargingStrike = false;
		target.takeDamage(28);
		return true;
	}
	
	public void block() {
		blocking = true;
	}
	
	@Override
	public void takeDamage(int damage) {
	    if (damage <= 0) {
	        return;
	    }
	    int absorbed = 0;

	    // figure out how much the armor blocks before wearing it down
	    if (armor > 50) {
	        absorbed = damage / 2;
	    } else if (armor > 0) {
	        absorbed = damage / 4;
	    }
	    armor -= damage;
	    
	    if (armor < 0) {
	        armor = 0;
	    }
	    int remainingDmg = damage - absorbed;
	   
	    // block cuts the damage left over from armor and only works once
	    if (blocking == true) {
	    		remainingDmg /= 2;
	    		blocking = false;
	    }
	    super.takeDamage(remainingDmg);
	}

    @Override
    public String resourceStatus() {
        return "Armor: " + armor + "/100";
    }

    @Override
    public void showActions() {
        System.out.println("1. Slash\n2. Block\n3. Charge Focused Strike (15 armor)");
    }

    @Override
    public int actionCount() {
        return 3;
    }

    @Override
    public boolean act(int choice, Enemy enemy) {
        if (choice == 1) {
            slash(enemy);
        } else if (choice == 2) {
            block();
            System.out.println("Mercenary prepares to block.");
        } else {
            if (!chargeFocusedStrike()) {
                System.out.println("Not enough armor. Choose something else!");
                return false;
            }
            System.out.println("Mercenary starts charging Focused Strike!");
        }
        return true;
    }

    @Override
    public boolean automaticAction(Enemy enemy) {
        if (!releaseFocStrike(enemy)) {
            return false;
        }
        System.out.println("Mercenary releases Focused Strike!");
        return true;
    }

    @Override
    public void clearCombatEffects() {
        super.clearCombatEffects();
        blocking = false;
        chargingStrike = false;
    }

    @Override
    public void resupply() {
        armor = Math.min(100, armor + 30);
        System.out.println("Armor repaired. " + resourceStatus());
    }
}
