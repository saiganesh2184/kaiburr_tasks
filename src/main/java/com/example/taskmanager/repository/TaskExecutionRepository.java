package com.example.taskmanager.repository;

import com.example.taskmanager.model.TaskExecution;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskExecutionRepository extends MongoRepository<TaskExecution, String> {
}