import java.io.*;
import java.util.*;

public class TaskManager {
    static ArrayList<Task> tasks = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static String FILE = "tasks.txt";

    public static void main(String[] args) {
        loadTasks();

        while (true) {
            System.out.println("\n=== TASK MANAGER ===");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Completed");
            System.out.println("4. Save & Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> addTask();
                case 2 -> viewTasks();
                case 3 -> completeTask();
                case 4 -> {
                    saveTasks();
                    System.out.println("Saved. Closing...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void addTask() {
        System.out.print("Enter task title: ");
        String title = sc.nextLine();

        System.out.print("Priority (Low/Medium/High): ");
        String priority = sc.nextLine();

        System.out.print("Due Date (DD-MM-YYYY): ");
        String due = sc.nextLine();

        tasks.add(new Task(title, priority, due));
        System.out.println("Task added!");
    }

    static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks added.");
            return;
        }

        System.out.println("\n=== Your Tasks ===");
        int i = 1;
        for (Task t : tasks) {
            System.out.println(i++ + ". " + t.title + 
                " [" + t.priority + "]" +
                " | Due: " + t.dueDate +
                (t.isDone ? " ✔" : ""));
        }
    }

    static void completeTask() {
        viewTasks();
        if (tasks.isEmpty()) return;

        System.out.print("Enter task number: ");
        int index = sc.nextInt();

        if (index > 0 && index <= tasks.size()) {
            tasks.get(index - 1).isDone = true;
            System.out.println("Marked completed!");
        } else {
            System.out.println("Invalid number.");
        }
    }

    static void saveTasks() {
        try (FileWriter fw = new FileWriter(FILE)) {
            for (Task t : tasks) {
                fw.write(t + "\n");
            }
        } catch (Exception e) {
            System.out.println("Error saving tasks.");
        }
    }

    static void loadTasks() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                tasks.add(Task.fromString(line));
            }
        } catch (Exception ignored) {}
    }
}
