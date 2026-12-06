
public class Commando extends Player{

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
			enemy.takeDamage(15);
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

    @Override
    public String resourceStatus() {
        return "Ammo: " + ammo;
    }

    @Override
    public void showActions() {
        System.out.println("1. Shoot (1 ammo)\n2. Kick");
    }

    @Override
    public int actionCount() {
        return 2;
    }

    @Override
    public boolean act(int choice, Enemy enemy) {
        if (choice == 1) {
            // let the player choose again if they try to shoot with no ammo
            if (ammo == 0) {
                System.out.println("Out of ammo! Choose something else.");
                return false;
            }
            shoot(enemy);
        } else {
            meleeAttack(enemy);
        }
        return true;
    }

    @Override
    public void resupply() {
        collectAmmo(5);
        System.out.println("Recovered 5 rounds!");
    }
}
