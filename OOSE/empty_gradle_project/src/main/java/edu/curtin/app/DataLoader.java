package edu.curtin.app;
import java.util.*;
import java.io.*;
import java.util.logging.Logger;
import java.util.logging.Level;


public class DataLoader {
    private static final Logger logger = Logger.getLogger(DataLoader.class.getName());
    // Method to load task data from a file
    public static List<Task> loadData(String filePath) {
        List<Task> tasks = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Split each line into fields using semicolon as delimiter
                String[] fields = line.split(";");
                String parentId = fields[0].trim();
                String taskId = fields[1].trim();
                String description = fields[2].trim();
                int effortEstimate = fields.length > 3 ? Integer.parseInt(fields[3].trim()) : 0;
                Task task = new Task(parentId, taskId, description, effortEstimate);
                tasks.add(task);  // Add the new Task object to the list of tasks
            }
        } catch (IOException e) {
            System.err.println("Error loading data from file: " + e.getMessage());
            logger.log(Level.SEVERE, "Could not load data from file", e);
        }

        return tasks;
    }
}
