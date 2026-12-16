import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean isRunning = true;

        System.out.println("Welcome to task manager cli.");

        while (isRunning) {
            System.out.println("Please select an option( 1 - 4 )");
            System.out.println("1. Add task | 2. Remove tasks | 3. View tasks | 4. Quit");
            int usrChoice = Integer.parseInt(scanner.nextLine());

            switch (usrChoice) {
                case 1 -> System.out.println("Add task");
                case 2 -> System.out.println("Remove task");
                case 3 -> System.out.println("View tasks");
                case 4 -> isRunning = false;
                default -> System.out.println("Invalid option. Please choose an option between 1 and 4.");
            }
        }
    }

}
