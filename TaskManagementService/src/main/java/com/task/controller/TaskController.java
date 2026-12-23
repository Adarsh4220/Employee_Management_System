package com.task.controller;

import java.util.List;

import com.task.dto.TaskStatusRequest;
import org.springframework.web.bind.annotation.*;

import com.task.dto.TaskRequest;

import com.task.entity.Task;
import com.task.service.TaskService;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public Task createTask(
            @RequestBody TaskRequest request,
            @RequestHeader("Authorization") String token) {

        return taskService.createTask(request, token);
    }

    @GetMapping
    public List<Task> getAllTasks() {

        return taskService.getAllTasks();
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) {

        return taskService.getTaskById(id);
    }

    @GetMapping("/employee/{employeeId}")
    public List<Task> getEmployeeTasks(
            @PathVariable Long employeeId) {

        return taskService.getEmployeeTasks(employeeId);
    }

    @PutMapping("/{id}/status")
    public Task updateStatus(
            @PathVariable Long id,
            @RequestBody TaskStatusRequest request) {

        return taskService.updateStatus(
                id, request.getStatus());
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {

        taskService.deleteTask(id);

        return "Task deleted successfully";
    }
}