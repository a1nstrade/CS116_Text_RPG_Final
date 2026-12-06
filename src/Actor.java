
public class Actor {

	private String name;
	private int health;
	private int maxHealth;
	private int burnTimer;
	private boolean flinch = false;
	
	public Actor(String name, int health) {
		this.name = name;
		this.health = health;
		this.maxHealth = health;
	}
	
	public void heal(int amount) {
		if (amount > 0) {
			health += amount;
		}
		if (health > maxHealth) {
			health = maxHealth;
		}
	}
	public boolean isAlive() {
		if (health <= 0) {
			return false;
		} else {
			return true;
		}
	}
	public void takeDamage(int damage) {
		if (damage > 0) {
			health -= damage;
		}
		if (health < 0) {
			health = 0;
		}
	}
	// burn always starts at three turns, even if the actor is already burning
	public void applyBurn() {
		burnTimer = 3;
	}
	public void processBurn() {
		if(burnTimer > 0) {
			takeDamage(3);
			// count down after dealing this turn's burn damage
			burnTimer--;
		}
	}
	public int getHealth() {
		return health;
	}
	
	public String getName() {
		return name;
	}
	
	public void applyFlinch() {
		flinch = true;
	}
	
	public boolean consumeFlinch() {
		// use up the flinch so it only skips one attack
		if (flinch == true) {
			flinch = false;
			return true;
		} else {
			return false;
		}
	}
	

    public int getMaxHealth() {
        return maxHealth;
    }

    public void clearCombatEffects() {
        burnTimer = 0;
        flinch = false;
    }
}
