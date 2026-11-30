import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
    		Scanner input = new Scanner(System.in);
        Commando Comm = new Commando();
        Lemurian enemy = new Lemurian();

		int turn = 1;
        while (Comm.isAlive() && enemy.isAlive()){    
        		System.out.println("\n[" + "Turn: " + turn + "]________________________________"
        				+ "\nCommando HP: " + Comm.getHealth()
        				+ "\nLemurian HP: " + enemy.getHealth()
        				+ "\nRemaining Ammo: " + Comm.getAmmo()
        				+ "\n________________________________");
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
        		
        		if (enemy.isAlive()) {
        			enemy.attack(Comm);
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