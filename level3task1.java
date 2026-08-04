package Cognify;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Helper Task class representing single task data
class TaskItem {
    private int id;
    private String title;
    private String description;
    private boolean isCompleted;

    public TaskItem(int id, String title, String description, boolean isCompleted) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.isCompleted = isCompleted;
    }

    // Getters & Setters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public boolean isCompleted() { return isCompleted; }
    public void setCompleted(boolean completed) { isCompleted = completed; }

    // Formats task data for file storage (using commas or pipe delimiters)
    public String toFileString() {
        return id + "||" + title + "||" + description + "||" + isCompleted;
    }

    // Displays task details formatted for console
    @Override
    public String toString() {
        String status = isCompleted ? "[✓] Completed" : "[ ] Pending";
        return String.format("ID: %d | Status: %s | Title: %s | Description: %s", id, status, title, description);
    }
}

public class level3task1 {
    private static final String FILE_NAME = "tasks.txt";
    private static final List<TaskItem> taskList = new ArrayList<>();
    private static int nextTaskId = 1;
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Step 1 & 2: Load existing task data from file on startup with error handling
        loadTasksFromFile();

        boolean exit = false;

        while (!exit) {
            System.out.println("\n==========================================");
            System.out.println("   PERSISTENT TASK MANAGER (FILE I/O)    ");
            System.out.println("==========================================");
            System.out.println("1. Create Task (Add)");
            System.out.println("2. Read Tasks (View All)");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Mark Task Complete / Incomplete");
            System.out.println("6. Exit");
            System.out.print("Choose an option (1-6): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a valid number.");
                scanner.next();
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

    // Create a new task and save to file
    private static void createTask() {
        System.out.print("\nEnter Task Title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Enter Task Description: ");
        String description = scanner.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Task title cannot be empty!");
            return;
        }

        TaskItem newTask = new TaskItem(nextTaskId++, title, description, false);
        taskList.add(newTask);
        saveTasksToFile(); // Persist changes
        System.out.println("✓ Task created and saved to " + FILE_NAME);
    }

    // Read and display tasks from memory
    private static void readTasks() {
        System.out.println("\n--- CURRENT TASKS ---");
        if (taskList.isEmpty()) {
            System.out.println("No tasks available in memory or file.");
            return;
        }
        for (TaskItem task : taskList) {
            System.out.println(task);
        }
    }

    // Update existing task details and persist changes
    private static void updateTask() {
        if (taskList.isEmpty()) {
            System.out.println("\nNo tasks available to update.");
            return;
        }

        System.out.print("\nEnter Task ID to update: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid ID format!");
            scanner.next();
            return;
        }

        int id = scanner.nextInt();
        scanner.nextLine();

        TaskItem task = findTaskById(id);

        if (task != null) {
            System.out.print("Enter new Title (Leave blank to keep current): ");
            String newTitle = scanner.nextLine().trim();
            if (!newTitle.isEmpty()) {
                task.setTitle(newTitle);
            }

            System.out.print("Enter new Description (Leave blank to keep current): ");
            String newDesc = scanner.nextLine().trim();
            if (!newDesc.isEmpty()) {
                task.setDescription(newDesc);
            }

            saveTasksToFile(); // Persist changes
            System.out.println("✓ Task updated and saved!");
        } else {
            System.out.println("Task with ID " + id + " not found.");
        }
    }

    // Delete task and persist changes
    private static void deleteTask() {
        if (taskList.isEmpty()) {
            System.out.println("\nNo tasks available to delete.");
            return;
        }

        System.out.print("\nEnter Task ID to delete: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid ID format!");
            scanner.next();
            return;
        }

        int id = scanner.nextInt();
        scanner.nextLine();

        TaskItem task = findTaskById(id);

        if (task != null) {
            taskList.remove(task);
            saveTasksToFile(); // Persist changes
            System.out.println("✓ Task ID " + id + " deleted and updated in file!");
        } else {
            System.out.println("Task with ID " + id + " not found.");
        }
    }

    // Toggle completion status and persist changes
    private static void toggleCompleteTask() {
        if (taskList.isEmpty()) {
            System.out.println("\nNo tasks available.");
            return;
        }

        System.out.print("\nEnter Task ID to toggle completion: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid ID format!");
            scanner.next();
            return;
        }

        int id = scanner.nextInt();
        scanner.nextLine();

        TaskItem task = findTaskById(id);

        if (task != null) {
            task.setCompleted(!task.isCompleted());
            saveTasksToFile(); // Persist changes
            System.out.println("✓ Task status updated!");
        } else {
            System.out.println("Task with ID " + id + " not found.");
        }
    }

    // Helper: Find task by ID
    private static TaskItem findTaskById(int id) {
        for (TaskItem task : taskList) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    // File I/O Method: Save tasks to tasks.txt with exception handling
    private static void saveTasksToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (TaskItem task : taskList) {
                writer.write(task.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving tasks to file: " + e.getMessage());
        }
    }

    // File I/O Method: Read tasks from tasks.txt with exception handling
    private static void loadTasksFromFile() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No existing task file found (" + FILE_NAME + "). Starting with a clean list.");
            return;
        }

        int maxId = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split("\\|\\|");
                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0]);
                    String title = parts[1];
                    String description = parts[2];
                    boolean isCompleted = Boolean.parseBoolean(parts[3]);

                    taskList.add(new TaskItem(id, title, description, isCompleted));

                    if (id > maxId) {
                        maxId = id;
                    }
                }
            }
            nextTaskId = maxId + 1; // Set ID tracker higher than highest loaded ID
            System.out.println("Successfully loaded " + taskList.size() + " tasks from " + FILE_NAME);
        } catch (IOException e) {
            System.err.println("Error reading tasks from file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Error parsing task file data. File may be corrupted.");
        }
    }
}