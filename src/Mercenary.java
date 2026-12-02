
public class Mercenary extends Actor {
	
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
		
		armor -= 15;
		chargingStrike = true;
		return true;
	}
	
	public boolean releaseFocStrike(Actor target) {
		if (chargingStrike == false) {
			return false;
		}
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
	   
	    if (blocking == true) {
	    		remainingDmg /= 2;
	    		blocking = false;
	    }
	    super.takeDamage(remainingDmg);
	}
}
