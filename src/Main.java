import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskManager taskManager = new TaskManager();

        boolean isRunning = true;

        System.out.println("Welcome to task manager cli.");

        while (isRunning) {
            System.out.println("Please select an option( 1 - 4 )");
            System.out.println("1. Add task | 2. Remove tasks | 3. View tasks | 4. Quit");
            int usrChoice = intInputValidator(scanner, 1, 4);

            switch (usrChoice) {
                case 1 -> addTask(scanner, taskManager);
                case 2 -> removeTask(scanner, taskManager);
                case 3 -> viewTasks(taskManager);
                case 4 -> isRunning = false;
                default -> System.out.println("Invalid option. Please choose an option between 1 and 4.");
            }
        }
    }

    public static void addTask(Scanner scanner, TaskManager taskManager) {
        System.out.println("Add Task");

        System.out.print("Task name: ");
        String taskName = scanner.nextLine();

        System.out.print("Task Status (1. Completed | 2. Not Completed | 3. Ongoing): ");
        int taskStatusId = intInputValidator(scanner, 1, 3);
        TaskStatus taskStatus = TaskStatus.getTaskFromId(taskStatusId);

        taskManager.addTask(taskName, taskStatus);
    }

    public static void removeTask(Scanner scanner, TaskManager taskManager) {
        System.out.println("Remove Task");

        System.out.print("Task name: ");
        String taskName = scanner.nextLine();

        boolean removeTask = taskManager.removeTask(taskName);

        if (removeTask) {
            System.out.println(taskName + " task removed");
        } else {
            System.out.println("Task Not Found");
        }
    }

    public static void viewTasks(TaskManager taskManager) {
        Map<Integer, Task> tasks = taskManager.getAllTasks();

        if (tasks.isEmpty()) {
            System.out.println("No tasks yet");
            return;
        }

        for (Task task : tasks.values()) {
            System.out.println(task + "\n");
        }
    }

    public static int intInputValidator(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number");
            }
        }
    }

    private static int intInputValidator(Scanner scanner, int min, int max) {

        while (true) {
            int intValue = intInputValidator(scanner);
            if (intValue < min | intValue > max) {
                System.out.println("Please enter a value between " + min + " and " + max);
                continue;
            }
            return intValue;
        }
    }

}
