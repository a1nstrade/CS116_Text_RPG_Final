
public class Commando extends Actor{

	private int ammo;
	
	public Commando() {
		super("Commando", 110);
		ammo = 20;
	}
	
	public int getAmmo() {
		return ammo;
	}
	
	public void shoot(Actor enemy) {
		if (ammo > 0) {
			ammo -= 1;
			enemy.takeDamage(12);
		} else {
			System.out.println("Can't shoot! Out of ammo.");
		}
	}
	
	public void collectAmmo(int amount) {
		if (amount > 0) {
			ammo += amount;
		}
	}
	
	public void meleeAttack(Actor enemy) {
		enemy.takeDamage(5);
	}
}
