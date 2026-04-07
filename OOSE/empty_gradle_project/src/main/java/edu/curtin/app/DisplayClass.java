package edu.curtin.app;
import java.util.*;
import java.io.*;

public class DisplayClass {
    // Method to display the Work Breakdown Structure (WBS)

    public static void displayWBS(List<Task> tasks) {
        displayWBS(tasks, "", "");
    }
    // Recursive  method to display the WBS
    private static void displayWBS(List<Task> tasks, String parentId, String indent) {
        for (Task task : tasks) {
            if (task.getParentId().equals(parentId)) {
                System.out.println(indent + task.getTaskId() + ": " + task.getDescription() +
                                  ", effort = " + task.getEffortEstimate());
                displayWBS(tasks, task.getTaskId(), indent + "  ");
            }
        }
    }
    // Method to display effort summary
    public static void displayEffortSummary(List<Task> tasks) {
        int totalKnownEffort = 0;
        int unknownTasks = 0;

        // Calculate total known effort and count unknown tasks

        for (Task task : tasks) {
            totalKnownEffort += task.getEffortEstimate();
            if (task.getEffortEstimate() == 0 && hasNoSubtasks(task.getTaskId(), tasks)) {
                unknownTasks++;
            }
        }

        System.out.println("Total known effort = " + totalKnownEffort);
        System.out.println("Unknown tasks = " + unknownTasks);
    }
    // Method to check if a task has no subtasks

    private static boolean hasNoSubtasks(String taskId, List<Task> tasks) {
        for (Task task : tasks) {
            if (task.getParentId().equals(taskId)) {
                return false; // Task has subtasks
            }
        }
        return true; // Task has no subtasks
    }
}
