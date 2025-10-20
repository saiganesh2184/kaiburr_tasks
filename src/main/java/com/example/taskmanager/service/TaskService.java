package com.example.taskmanager.service;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.TaskExecution;
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    // Get all tasks
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // Get one task
    public Optional<Task> getTaskById(String id) {
        return taskRepository.findById(id);
    }

    // Add new task
    public Task addTask(Task task) {
        return taskRepository.save(task);
    }

    // Delete task
    public void deleteTask(String id) {
        taskRepository.deleteById(id);
    }

    // Execute task command
    public TaskExecution executeCommand(Task task) {
        TaskExecution execution = new TaskExecution();
        try {
            Process process = Runtime.getRuntime().exec(task.getCommand());
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));

            StringBuilder output = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }

            int exitCode = process.waitFor();
            execution.setExitCode(exitCode);
            execution.setStatus(exitCode == 0 ? "SUCCESS" : "FAILED");
            execution.setOutput(output.toString());

        } catch (Exception e) {
            execution.setStatus("FAILED");
            execution.setOutput(e.getMessage());
            execution.setExitCode(-1);
        }

        execution.setEndTime(LocalDateTime.now());
        task.getTaskExecutions().add(execution);
        taskRepository.save(task);
        return execution;
    }
}
