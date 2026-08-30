package com.taskmanager.controller;

import com.taskmanager.dto.request.CreateTaskRequest;
import com.taskmanager.dto.request.UpdateTaskRequest;
import com.taskmanager.dto.response.ApiResponse;
import com.taskmanager.dto.response.TaskResponse;
import com.taskmanager.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
@Tag(name = "Task Management", description = "Task management and tracking")
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    @Operation(summary = "Create a new task")
    public ResponseEntity<ApiResponse<TaskResponse>> createTask(
            @Valid @RequestBody CreateTaskRequest request,
            Authentication authentication) {
        TaskResponse response = taskService.createTask(request, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<TaskResponse>builder()
                        .success(true)
                        .message("Task created successfully")
                        .data(response)
                        .statusCode(HttpStatus.CREATED.value())
                        .build());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get task by ID")
    public ResponseEntity<ApiResponse<TaskResponse>> getTaskById(@PathVariable Long id) {
        TaskResponse response = taskService.getTaskById(id);
        return ResponseEntity.ok(ApiResponse.<TaskResponse>builder()
                .success(true)
                .message("Task retrieved successfully")
                .data(response)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/project/{projectId}")
    @Operation(summary = "Get tasks by project")
    public ResponseEntity<ApiResponse<List<TaskResponse>>> getTasksByProject(@PathVariable Long projectId) {
        List<TaskResponse> response = taskService.getTasksByProject(projectId);
        return ResponseEntity.ok(ApiResponse.<List<TaskResponse>>builder()
                .success(true)
                .message("Tasks retrieved successfully")
                .data(response)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/assigned")
    @Operation(summary = "Get assigned tasks for current user")
    public ResponseEntity<ApiResponse<List<TaskResponse>>> getAssignedTasks(Authentication authentication) {
        List<TaskResponse> response = taskService.getAssignedTasks(authentication.getName());
        return ResponseEntity.ok(ApiResponse.<List<TaskResponse>>builder()
                .success(true)
                .message("Assigned tasks retrieved successfully")
                .data(response)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @GetMapping("/search")
    @Operation(summary = "Search and filter tasks")
    public ResponseEntity<ApiResponse<Page<TaskResponse>>> searchTasks(
            @Parameter(description = "Keyword to search in title and description")
            @RequestParam(required = false) String keyword,
            @Parameter(description = "Task status filter")
            @RequestParam(required = false) String status,
            @Parameter(description = "Priority filter")
            @RequestParam(required = false) String priority,
            @Parameter(description = "Assignee ID filter")
            @RequestParam(required = false) Long assigneeId,
            @Parameter(description = "Project ID filter")
            @RequestParam(required = false) Long projectId,
            @Parameter(description = "Team ID filter")
            @RequestParam(required = false) Long teamId,
            @Parameter(description = "Due date from")
            @RequestParam(required = false) LocalDate dueDateFrom,
            @Parameter(description = "Due date to")
            @RequestParam(required = false) LocalDate dueDateTo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") Sort.Direction sortOrder) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortOrder, sortBy));
        Page<TaskResponse> response = taskService.searchTasks(
                keyword, status, priority, assigneeId, projectId, teamId, dueDateFrom, dueDateTo, pageable);

        return ResponseEntity.ok(ApiResponse.<Page<TaskResponse>>builder()
                .success(true)
                .message("Tasks searched successfully")
                .data(response)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update task")
    public ResponseEntity<ApiResponse<TaskResponse>> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody UpdateTaskRequest request) {
        TaskResponse response = taskService.updateTask(id, request);
        return ResponseEntity.ok(ApiResponse.<TaskResponse>builder()
                .success(true)
                .message("Task updated successfully")
                .data(response)
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete task")
    public ResponseEntity<ApiResponse<Void>> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .message("Task deleted successfully")
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @PatchMapping("/{id}/assign/{assigneeId}")
    @Operation(summary = "Assign task to a user")
    public ResponseEntity<ApiResponse<Void>> assignTask(
            @PathVariable Long id,
            @PathVariable Long assigneeId,
            Authentication authentication) {
        taskService.assignTask(id, assigneeId, authentication.getName());
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .message("Task assigned successfully")
                .statusCode(HttpStatus.OK.value())
                .build());
    }

    @PatchMapping("/{id}/status/{status}")
    @Operation(summary = "Change task status")
    public ResponseEntity<ApiResponse<Void>> changeTaskStatus(
            @PathVariable Long id,
            @PathVariable String status) {
        taskService.changeTaskStatus(id, status);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .message("Task status changed successfully")
                .statusCode(HttpStatus.OK.value())
                .build());
    }
}
