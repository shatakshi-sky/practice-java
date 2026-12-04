
import java.util.Scanner;

public class AdventureGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int health = 100;

        System.out.println("=== THE MYSTERY FOREST ===");
        System.out.println("You are lost in a mysterious forest.");
        System.out.println("You have 100 health points.");

        System.out.println("\nChoose your path:");
        System.out.println("1. Enter the dark cave");
        System.out.println("2. Cross the river");
        System.out.println("3. Climb the mountain");

        System.out.print("\nYour choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                health -= 30;
                System.out.println("You encountered a wild creature!");
                break;

            case 2:
                health -= 10;
                System.out.println("The river was difficult to cross!");
                break;

            case 3:
                health += 20;
                System.out.println("You discovered a healing potion!");
                break;

            default:
                System.out.println("Invalid choice!");
                sc.close();
                return;
        }

        System.out.println("\nRemaining health: " + health);

        if (health >= 100) {
            System.out.println("Amazing! You are fully energized.");
        } else if (health > 50) {
            System.out.println("You survived the adventure!");
        } else {
            System.out.println("Your journey ends here!");
        }

        sc.close();
    }
}
