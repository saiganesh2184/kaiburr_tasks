package com.example.taskmanager.model;

import java.time.LocalDateTime;

public class TaskExecution {
    private String id;
    private String status;
    private int exitCode;
    private String output;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public TaskExecution() {
        this.startTime = LocalDateTime.now();
        this.status = "RUNNING";
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getExitCode() { return exitCode; }
    public void setExitCode(int exitCode) { this.exitCode = exitCode; }

    public String getOutput() { return output; }
    public void setOutput(String output) { this.output = output; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
}
