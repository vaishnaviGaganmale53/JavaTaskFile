import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {

    static ArrayList<Task> taskList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static final String FILE_NAME = "tasks.txt";

    public static void main(String[] args) {

        loadTasksFromFile(); // 🔹 Load existing tasks

        while (true) {
            System.out.println("\n--- TASK MANAGER MENU ---");
            System.out.println("1. Create Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println(" Invalid input. Enter a number.");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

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
                    saveTasksToFile(); // 🔹 Save before exit
                    System.out.println("Exiting application...");
                    sc.close();
                    return;
                default:
                    System.out.println(" Invalid choice.");
            }
        }
    }

    // CREATE
    static void createTask() {
        System.out.print("Enter task name: ");
        String name = sc.nextLine();
        taskList.add(new Task(name));
        saveTasksToFile();
        System.out.println("Task created.");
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
            System.out.println(" Invalid number.");
            sc.next();
            return;
        }

        int index = sc.nextInt() - 1;
        sc.nextLine();

        if (index >= 0 && index < taskList.size()) {
            System.out.print("Enter new task name: ");
            String newName = sc.nextLine();
            taskList.get(index).setTaskName(newName);
            saveTasksToFile();
            System.out.println(" Task updated.");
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
            System.out.println("Invalid number.");
            sc.next();
            return;
        }

        int index = sc.nextInt() - 1;

        if (index >= 0 && index < taskList.size()) {
            taskList.remove(index);
            saveTasksToFile();
            System.out.println(" Task deleted.");
        } else {
            System.out.println(" Invalid task number.");
        }
    }

    // 🔹 FILE I/O: SAVE
    static void saveTasksToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Task task : taskList) {
                writer.write(task.getTaskName());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println(" Error saving tasks to file.");
        }
    }

    // 🔹 FILE I/O: LOAD
    static void loadTasksFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists())
            return;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                taskList.add(new Task(line));
            }
        } catch (IOException e) {
            System.out.println(" Error loading tasks from file.");
        }
    }
}
