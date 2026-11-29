
public class Main {

	public static void main(String[] args) {

	Commando Comm = new Commando();
	
	Actor enemy = new Actor("Lemurian", 50);
	
	System.out.println(enemy.getHealth());
	Comm.meleeAttack(enemy);
	System.out.println(enemy.getHealth());
	}
}
