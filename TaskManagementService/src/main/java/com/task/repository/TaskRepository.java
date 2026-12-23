package com.task.repository;

import com.task.entity.Task;
import com.task.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByEmployeeId(Long employeeId);
//    List<Task> findByStatus(TaskStatus status);
//    List<Task> findByEmployeeAndStatus(Long employeeId, TaskStatus status);
}
