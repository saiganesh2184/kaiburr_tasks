package com.example.taskmanager.controller;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.TaskExecution;
import com.example.taskmanager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService service;

    // Get all tasks
    @GetMapping
    public List<Task> getAllTasks() {
        return service.getAllTasks();
    }

    // Get task by ID
    @GetMapping("/{id}")
    public Optional<Task> getTask(@PathVariable String id) {
        return service.getTaskById(id);
    }

    // Add new task
    @PostMapping
    public Task addTask(@RequestBody Task task) {
        return service.addTask(task);
    }

    // Delete task
    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable String id) {
        service.deleteTask(id);
        return "Task deleted with id: " + id;
    }

    // Execute a command for a task
    @PostMapping("/{id}/execute")
    public TaskExecution executeTask(@PathVariable String id) {
        Optional<Task> taskOpt = service.getTaskById(id);
        if (taskOpt.isPresent()) {
            return service.executeCommand(taskOpt.get());
        } else {
            throw new RuntimeException("Task not found with id: " + id);
        }
    }
}
