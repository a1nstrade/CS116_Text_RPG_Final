import java.util.Scanner;

public class GameInput {
    private final Scanner scanner;
    private boolean ended;

    public GameInput(Scanner scanner) {
        this.scanner = scanner;
    }

    public boolean hasEnded() {
        return ended;
    }

    public int choose(int max) {
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(line);
                if (choice >= 1 && choice <= max) {
                    return choice;
                }
            } catch (NumberFormatException ignored) {

            	// give invalid answers the same retry prompt.
            }
            System.out.println("Enter a number from 1 to " + max + ".");
        }
        // zero tells the caller there's no more input
        ended = true;
        return 0;
    }
}
