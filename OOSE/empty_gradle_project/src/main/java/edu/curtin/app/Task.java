package edu.curtin.app;

    // Task class to contain fields of data file
public class Task {
    private String parentId;
    private String taskId;
    private String description;
    private int effortEstimate;

    public Task(String parentId, String taskId, String description, int effortEstimate) {
        this.parentId = parentId;
        this.taskId = taskId;
        this.description = description;
        this.effortEstimate = effortEstimate;
    }

    // Getters
    public String getParentId() {
        return parentId;
    }

    public String getTaskId() {
        return taskId;
    }

    public String getDescription() {
        return description;
    }

    public int getEffortEstimate() {
        return effortEstimate;
    }
    // setters
    public void setEffortEstimate(int effortEstimate) {
        this.effortEstimate = effortEstimate;
    }

    @Override
    public String toString() {
        return taskId + " - " + description + " (Estimate: " + effortEstimate + ")";
    }
    
}
