package com.example.taskmanager;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Add a new task with validation
    public Task addTask(String title) {

        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Task title cannot be empty"
            );
        }

        if (title.trim().length() > 100) {
            throw new IllegalArgumentException(
                "Task title cannot exceed 100 characters"
            );
        }

        Task task = new Task();
        task.setTitle(title.trim());
        task.setCompleted(false);

        return taskRepository.save(task);
    }

    // Get all tasks
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // Delete a task
    public boolean deleteTask(Long id) {

        if (!taskRepository.existsById(id)) {
            return false;
        }

        taskRepository.deleteById(id);
        return true;
    }

    // Mark task as completed
    public boolean completeTask(int id) {

        Task task = taskRepository.findById((long) id).orElse(null);

        if (task == null) {
            return false;
        }

        task.setCompleted(true);
        taskRepository.save(task);

        return true;
    }

    // Update task title with validation
    public boolean updateTask(Long id, String title) {

        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Task title cannot be empty"
            );
        }

        if (title.trim().length() > 100) {
            throw new IllegalArgumentException(
                "Task title cannot exceed 100 characters"
            );
        }

        Task task = taskRepository.findById(id).orElse(null);

        if (task == null) {
            return false;
        }

        task.setTitle(title.trim());
        taskRepository.save(task);

        return true;
    }
}