import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {

    static ArrayList<Task> taskList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- TASK MANAGER MENU ---");
            System.out.println("1. Create Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            // 🔒 INPUT VALIDATION
            if (!sc.hasNextInt()) {
                System.out.println(" Invalid input! Please enter a number.");
                sc.next(); // discard wrong input
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    createTask();
                    break;

                case 2:
                    viewTasks();
                    break;

                case 3:
                    updateTask();
                    break;

                case 4:
                    deleteTask();
                    break;

                case 5:
                    System.out.println("Exiting application...");
                    sc.close();
                    return;

                default:
                    System.out.println(" Invalid choice. Try again.");
            }
        }
    }

    // CREATE
    static void createTask() {
        System.out.print("Enter task name: ");
        String name = sc.nextLine();
        taskList.add(new Task(name));
        System.out.println(" Task created successfully.");
    }

    // READ
    static void viewTasks() {
        if (taskList.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        System.out.println("\nTask List:");
        for (int i = 0; i < taskList.size(); i++) {
            System.out.println((i + 1) + ". " + taskList.get(i).getTaskName());
        }
    }

    // UPDATE
    static void updateTask() {
        viewTasks();
        if (taskList.isEmpty())
            return;

        System.out.print("Enter task number to update: ");

        if (!sc.hasNextInt()) {
            System.out.println(" Please enter a valid number.");
            sc.next();
            return;
        }

        int index = sc.nextInt() - 1;
        sc.nextLine();

        if (index >= 0 && index < taskList.size()) {
            System.out.print("Enter new task name: ");
            String newName = sc.nextLine();
            taskList.get(index).setTaskName(newName);
            System.out.println(" Task updated successfully.");
        } else {
            System.out.println(" Invalid task number.");
        }
    }

    // DELETE
    static void deleteTask() {
        viewTasks();
        if (taskList.isEmpty())
            return;

        System.out.print("Enter task number to delete: ");

        if (!sc.hasNextInt()) {
            System.out.println(" Please enter a valid number.");
            sc.next();
            return;
        }

        int index = sc.nextInt() - 1;

        if (index >= 0 && index < taskList.size()) {
            taskList.remove(index);
            System.out.println(" Task deleted successfully.");
        } else {
            System.out.println(" Invalid task number.");
        }
    }
}
