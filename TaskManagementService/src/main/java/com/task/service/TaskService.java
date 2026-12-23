package com.task.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.task.client.EmployeeClient;
import com.task.dto.EmployeeResponse;
import com.task.dto.TaskRequest;
import com.task.entity.Task;
import com.task.enums.TaskStatus;
import com.task.repository.TaskRepository;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    private final EmployeeClient employeeClient;

    public TaskService(
            TaskRepository taskRepository,
            EmployeeClient employeeClient) {

        this.taskRepository = taskRepository;
        this.employeeClient = employeeClient;
    }

    // Create task
    public Task createTask(TaskRequest request, String token) {

        if (request.getEmployeeId() == null) {
            throw new IllegalArgumentException(
                    "Employee ID is required");
        }

        // Verify employee using JWT token
        EmployeeResponse employee =
                employeeClient.getEmployeeById(
                        request.getEmployeeId(), token);

        if (employee == null || employee.getId() == null) {
            throw new IllegalStateException(
                    "Invalid response from Employee Service");
        }

        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setEmployeeId(employee.getId());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());
        task.setStatus(TaskStatus.PENDING);

        return taskRepository.save(task);
    }

    // Get all tasks
    public List<Task> getAllTasks() {

        return taskRepository.findAll();
    }

    // Get task by ID
    public Task getTaskById(Long id) {

        return taskRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Task not found"));
    }

    // Get tasks assigned to employee
    public List<Task> getEmployeeTasks(Long employeeId) {

        return taskRepository.findByEmployeeId(employeeId);
    }

    // Update task status
    public Task updateStatus(Long id, TaskStatus status) {

        if (status == null) {
            throw new IllegalArgumentException(
                    "Status is required");
        }

        Task task = getTaskById(id);

        task.setStatus(status);

        return taskRepository.save(task);
    }

    // Delete task
    public void deleteTask(Long id) {

        Task task = getTaskById(id);

        taskRepository.delete(task);
    }
}