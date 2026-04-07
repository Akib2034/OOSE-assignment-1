package edu.curtin.app;

import java.util.*;
import java.io.*;
import java.util.logging.Logger;
import java.util.logging.Level;

public class DataSaver {
    private static final Logger logger = Logger.getLogger(DataSaver.class.getName());
    // Method to save data to a file
    public static void saveData(String filename, Map<String, Task> tasks) {
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Task task : tasks.values()) {
                // Determine the parent ID (if empty, replace with a space)
                String parentId = task.getParentId().isEmpty() ? " " : task.getParentId();
                bw.write(parentId + ";" + task.getTaskId() + ";" + task.getDescription());
                if (task.getEffortEstimate() > 0) {
                    bw.write(";" + task.getEffortEstimate());
                }
                bw.write("\n");
            }
        } catch (IOException e) {
            System.err.println("Error saving data to file: " + e.getMessage());
            logger.log(Level.SEVERE, "Could not save data to file", e);
        }
    }
}
