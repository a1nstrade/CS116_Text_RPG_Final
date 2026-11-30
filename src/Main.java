
public class Main {

	public static void main(String[] args) {

	Commando Comm = new Commando();
	Actor enemy = new Actor("Lemurian", 50);
	
	System.out.println(Comm.getHealth());
	System.out.println(enemy.getHealth());
	Comm.shoot(enemy);
	System.out.println(Comm.getHealth());
	System.out.println(enemy.getHealth());
	Comm.takeDamage(10);
	System.out.println(Comm.getHealth());
	System.out.println(enemy.getHealth());
	Comm.shoot(enemy);
	System.out.println(Comm.isAlive());
	System.out.println(enemy.isAlive());
	}
}
