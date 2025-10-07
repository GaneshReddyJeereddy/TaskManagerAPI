package com.example.taskmanager.service;

import com.example.taskmanager.model.Task;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class TaskService {
    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    // Create a task
    public Task createTask(Task task) {
        task.setId(nextId++);
        tasks.add(task);
        return task;
    }

    // Get all tasks
    public List<Task> getAllTasks() {
        return tasks;
    }

    // Get a task by ID
    public Task getTaskById(int id) {
        return tasks.stream()
                .filter(t -> t.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Update a task
    public Task updateTask(int id, Task updatedTask) {
        Task existing = getTaskById(id);
        if (existing != null) {
            existing.setTitle(updatedTask.getTitle());
            existing.setDescription(updatedTask.getDescription());
            existing.setCompleted(updatedTask.isCompleted());
        }
        return existing;
    }

    // Delete a task
    public boolean deleteTask(int id) {
        return tasks.removeIf(t -> t.getId() == id);
    }
}
