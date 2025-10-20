package com.example.taskmanager.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.taskmanager.model.Task;
import java.util.List;

public interface TaskRepository extends MongoRepository<Task, String> {
    // 👇 Add this line to support search by "name" (or change to "title" if your Task uses title)
    List<Task> findByNameContainingIgnoreCase(String name);
}
