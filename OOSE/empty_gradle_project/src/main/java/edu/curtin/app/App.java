package edu.curtin.app;
import java.util.*;
import java.io.*;
import java.util.logging.Logger;
import java.util.logging.Level;


public class App {
    private static final Logger logger = Logger.getLogger(App.class.getName());

    public static void main(String[] args) {
        // Check if the filename argument is given
        if (args.length != 1) {
            logger.log(Level.SEVERE, "Missing file name");
            return;          // Exit the program if filename is missing
        }
        // Retrieve the filename 
        String filename = args[0];
        // Load tasks from the specified file
        Map<String, Task> tasks = new HashMap<>();
        List<Task> loadedTasks = DataLoader.loadData(filename);
        for (Task task : loadedTasks) {
            tasks.put(task.getTaskId(), task);
        }
        // Create an EstimationService instance
        EstimationService estimationService = new EstimationService();

        boolean quit = false;
        Scanner scanner = new Scanner(System.in);
        // Main loop of the application
        while (!quit) {
            // Display the Work Breakdown Structure (WBS) and effort summary
            DisplayClass.displayWBS(loadedTasks);
            DisplayClass.displayEffortSummary(loadedTasks);
            // Display menu options

            System.out.println("Menu Options:");
            System.out.println("1. Estimate effort");
            System.out.println("2. Configure"); 
            System.out.println("3. Quit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    // Prompt for task ID and estimate effort for the specified task
                    System.out.print("Enter task ID: ");
                    String taskId = scanner.next();
                    Task task = tasks.get(taskId);
                    if (task != null) {
                        estimationService.estimateEffort(task);
                    } else {
                        System.out.println("Task not found.");
                    }
                    break;
                case 2:
                    estimationService.configure();      // Configure estimation service
                    break;
                case 3:
                    quit = true;
                    System.out.println("Exiting App...");
                    break;
                default:
                    System.out.println("Invalid choice. Please type between 1 - 3.");
                    break;
            }
        }
        DataSaver.saveData(filename, tasks);    // Save updated data to the file
        scanner.close();
    }
}
