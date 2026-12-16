package com.example.taskmanager;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Display frontend
    @GetMapping("/")
    public String home() {
        return "redirect:/index.html";
    }

    // Add a task with error handling
    @PostMapping("/add")
    @ResponseBody
    public ResponseEntity<String> addTask(
            @RequestParam("title") String title) {

        try {
            taskService.addTask(title);
            return ResponseEntity.ok("Task Added Successfully");

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Display all tasks
    @GetMapping("/tasks")
    @ResponseBody
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    // Delete a task
    @DeleteMapping("/delete")
    @ResponseBody
    public String deleteTask(@RequestParam("id") Long id) {
        taskService.deleteTask(id);
        return "Task Deleted Successfully";
    }

    // Update task
    @PutMapping("/update")
    @ResponseBody
    public ResponseEntity<String> updateTask(
            @RequestParam("id") Long id,
            @RequestParam("title") String title) {

        try {
            boolean updated = taskService.updateTask(id, title);

            if (updated) {
                return ResponseEntity.ok("Task Updated Successfully");
            }

            return ResponseEntity.status(404).body("Task Not Found");

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Mark task as completed
    @PostMapping("/complete")
    public String completeTask(@RequestParam("id") int id) {
        taskService.completeTask(id);
        return "redirect:/";
    }
}