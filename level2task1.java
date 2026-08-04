package Cognify;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Step 1: Define a Task class with necessary attributes
class Task {
    private int id;
    private String title;
    private String description;
    private boolean isCompleted;

    public Task(int id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.isCompleted = false;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public boolean isCompleted() { return isCompleted; }
    public void setCompleted(boolean completed) { isCompleted = completed; }

    @Override
    public String toString() {
        String status = isCompleted ? "[✓] Completed" : "[ ] Pending";
        return String.format("ID: %d | Status: %s | Title: %s | Description: %s", id, status, title, description);
    }
}

public class level2task1 {
    private static final List<Task> taskList = new ArrayList<>();
    private static int nextTaskId = 1;
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            System.out.println("\n=================================");
            System.out.println("      TASK MANAGER (CRUD)        ");
            System.out.println("=================================");
            System.out.println("1. Create Task (Add)");
            System.out.println("2. Read Tasks (View All)");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Mark Task as Complete");
            System.out.println("6. Exit");
            System.out.print("Choose an option (1-6): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1 -> createTask();
                case 2 -> readTasks();
                case 3 -> updateTask();
                case 4 -> deleteTask();
                case 5 -> toggleCompleteTask();
                case 6 -> {
                    exit = true;
                    System.out.println("Exiting Task Manager. Goodbye!");
                }
                default -> System.out.println("Invalid choice! Please select 1-6.");
            }
        }
        scanner.close();
    }

    // Step 2: Implement functionality to CREATE a new task
    private static void createTask() {
        System.out.print("\nEnter Task Title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Enter Task Description: ");
        String description = scanner.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Task title cannot be empty!");
            return;
        }

        Task newTask = new Task(nextTaskId++, title, description);
        taskList.add(newTask);
        System.out.println("✓ Task created successfully!");
    }

    // Step 3: Develop a method to READ and display tasks
    private static void readTasks() {
        System.out.println("\n--- TASK LIST ---");
        if (taskList.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        for (Task task : taskList) {
            System.out.println(task);
        }
    }

    // Step 4: Allow users to UPDATE task details
    private static void updateTask() {
        if (taskList.isEmpty()) {
            System.out.println("\nNo tasks available to update.");
            return;
        }

        System.out.print("\nEnter Task ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Task taskToUpdate = findTaskById(id);

        if (taskToUpdate != null) {
            System.out.print("Enter new Title (Leave blank to keep current): ");
            String newTitle = scanner.nextLine().trim();
            if (!newTitle.isEmpty()) {
                taskToUpdate.setTitle(newTitle);
            }

            System.out.print("Enter new Description (Leave blank to keep current): ");
            String newDesc = scanner.nextLine().trim();
            if (!newDesc.isEmpty()) {
                taskToUpdate.setDescription(newDesc);
            }

            System.out.println("✓ Task updated successfully!");
        } else {
            System.out.println("Task with ID " + id + " not found.");
        }
    }

    // Step 5: Provide an option to DELETE tasks
    private static void deleteTask() {
        if (taskList.isEmpty()) {
            System.out.println("\nNo tasks available to delete.");
            return;
        }

        System.out.print("\nEnter Task ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Task taskToDelete = findTaskById(id);

        if (taskToDelete != null) {
            taskList.remove(taskToDelete);
            System.out.println("✓ Task ID " + id + " deleted successfully!");
        } else {
            System.out.println("Task with ID " + id + " not found.");
        }
    }

    // Additional feature: Mark task as completed
    private static void toggleCompleteTask() {
        if (taskList.isEmpty()) {
            System.out.println("\nNo tasks available.");
            return;
        }

        System.out.print("\nEnter Task ID to mark complete/incomplete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Task task = findTaskById(id);
        if (task != null) {
            task.setCompleted(!task.isCompleted());
            System.out.println("✓ Task status updated!");
        } else {
            System.out.println("Task with ID " + id + " not found.");
        }
    }

    // Helper method to locate a task by ID
    private static Task findTaskById(int id) {
        for (Task task : taskList) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }
}