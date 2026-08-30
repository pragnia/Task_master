package com.taskmanager.service;

import com.taskmanager.dto.request.CreateTaskRequest;
import com.taskmanager.dto.request.UpdateTaskRequest;
import com.taskmanager.dto.response.TaskResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

public interface TaskService {
    TaskResponse createTask(CreateTaskRequest request, String createdByEmail);
    TaskResponse getTaskById(Long taskId);
    List<TaskResponse> getTasksByProject(Long projectId);
    List<TaskResponse> getAssignedTasks(String userEmail);
    TaskResponse updateTask(Long taskId, UpdateTaskRequest request);
    void deleteTask(Long taskId);
    void assignTask(Long taskId, Long assigneeId, String assignerEmail);
    void changeTaskStatus(Long taskId, String status);
    Page<TaskResponse> searchTasks(String keyword, String status, String priority, 
                                    Long assigneeId, Long projectId, Long teamId,
                                    LocalDate dueDateFrom, LocalDate dueDateTo, Pageable pageable);
}
