
public class Actor {

	private String name;
	private int health;
	private int maxHealth;
	
	public Actor(String name, int health) {
		this.name = name;
		this.health = health;
		this.maxHealth = health;
		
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
	
	public int getHealth() {
		return health;
	}
	
	public String getName() {
		return name;
	}
	
	public void heal(int amount) {
		if (amount > 0) {
			health += amount;
		}
		if (health > maxHealth) {
			health = maxHealth;
		}
	}
	
}
