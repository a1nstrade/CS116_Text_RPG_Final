
public class Main {

	public static void main(String[] args) {

	Actor testActor = new Actor("Commando", 100);
	System.out.println(testActor.getHealth());
	testActor.takeDamage(30);
	System.out.println(testActor.getHealth());
	testActor.heal(20);
	System.out.println(testActor.getHealth());
	}
}
