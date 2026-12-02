import java.util.Scanner;
import java.util.Random;

public class CommandoTesting {

    public static void main(String[] args) {
    		Scanner input = new Scanner(System.in);
        Commando Comm = new Commando();
        Lemurian enemy = new Lemurian();

		int turn = 1;
		Random rand = new Random();
		
        while (Comm.isAlive() && enemy.isAlive()){
        		Comm.processBurn();
        		if (!Comm.isAlive()) {
        			break;
        		}
        		System.out.println("\n[" + "Turn: " + turn + "]________________________________"
        				+ "\nCommando HP: " + Comm.getHealth()
        				+ "\nLemurian HP: " + enemy.getHealth()
        				+ "\nRemaining Ammo: " + Comm.getAmmo()
        				+ "\n________________________________");
        		while (true) {
        		System.out.println("What will you do?: \n1. Shoot \n2. Kick");
        		
        		if (!input.hasNextInt()) {
        			System.out.println("\nPlease enter a number!");
        			input.next();
        			continue;
        		}
        		int choice = input.nextInt();
        		        		
        		if (choice == 1) {
        			if (Comm.getAmmo() <= 0) {
        				System.out.println("\nCan't shoot! Out of ammo.");
        				continue;
        			}
        			Comm.shoot(enemy);
        		} else if (choice == 2){
        			Comm.meleeAttack(enemy);
        		} else {
        			System.out.println("\nPlease choose a valid option");
        			continue;
        		}
        		break;
        		}
        		
        		if (enemy.isAlive()) {
        			enemy.processBurn();
        		}
        		
        		if (enemy.isAlive()) {
        			if (enemy.consumeFlinch() == true) {
        				System.out.println("Lemurian flinched at the heat!");
        			} else {
        				int decider = rand.nextInt(2);	
        				if (decider == 0) {
        					enemy.attack(Comm);
        				}
        				if (decider == 1) {
        					if (enemy.getBurnUses() > 0) {
        						enemy.burnAttack(Comm);
        					} else {
        						enemy.attack(Comm);
        					}
        				}
        			}
        		}
        		turn++;
        }
        
        if (Comm.isAlive()) {
        		System.out.println("Commando Wins");
        		System.out.println("Commando HP: " + Comm.getHealth() + " // Lemurian HP: " + enemy.getHealth()
        		+ " // Remaining Ammo: " + Comm.getAmmo());
        } else {
        		System.out.println("Lemurian Wins");
        		System.out.println("Commando HP: " + Comm.getHealth() + " // Lemurian HP: " + enemy.getHealth()
        		+ " // Remaining Ammo: " + Comm.getAmmo());
        }

    }

}