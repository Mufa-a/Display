import java.util.Scanner;

public class RadioButtonDemo {
    public static void main(String[] args) {
        String[] pets = {"Bird", "Cat", "Dog", "Rabbit", "Pig"};
        Scanner scanner = new Scanner(System.in);

        System.out.println("Select your favorite pet:");
        System.out.println("(Type the number next to your choice and press Enter)");

        // Display all options with empty circles
        for (int i = 0; i < pets.length; i++) {
            System.out.println((i + 1) + ". ◯ " + pets[i]);
        }

        System.out.print("\nEnter your choice (1-" + pets.length + "): ");
        int choice = scanner.nextInt();
        scanner.close();

        System.out.println("\nYour selection:");
        for (int i = 0; i < pets.length; i++) {
            if (i == choice - 1) {
                System.out.println("⬤ " + pets[i] + "  ← selected");
            } else {
                System.out.println("◯ " + pets[i]);
            }
        }

        if (choice >= 1 && choice <= pets.length) {
            System.out.println("\nYou selected: " + pets[choice - 1]);
        } else {
            System.out.println("\nInvalid choice.");
        }
    }
}