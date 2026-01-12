package com.example.task.model;

public class Task {
    private String title;
    private String assignedTo;
    private String status;
    private String dueDate;

    public Task(String title, String assignedTo, String status, String dueDate) {
        this.title = title;
        this.assignedTo = assignedTo;
        this.status = status;
        this.dueDate = dueDate;
    }

    // Getters
    public String getTitle() { return title; }
    public String getAssignedTo() { return assignedTo; }
    public String getStatus() { return status; }
    public String getDueDate() { return dueDate; }
}
