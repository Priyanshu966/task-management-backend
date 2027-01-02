package com.todo.task_management.controller;

import com.todo.task_management.dto.TaskRequest;
import com.todo.task_management.dto.TaskResponse;
import com.todo.task_management.service.TaskService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskRestController {

    private final TaskService taskService;

    public TaskRestController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks(
            Authentication authentication) {

        String email = authentication.getName();

        List<TaskResponse> tasks =
                taskService.getAllTasks(email);

        return ResponseEntity.ok(tasks);
    }

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            @Valid @RequestBody TaskRequest request,
            Authentication authentication
    ) {

        String email = authentication.getName();

        TaskResponse response =
                taskService.createTask(request, email);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<TaskResponse> updateTask(
            @PathVariable Long taskId,
            @Valid @RequestBody TaskRequest request,
            Authentication authentication
    ) {

        String email = authentication.getName();

        TaskResponse response =
                taskService.updateTask(taskId, request, email);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable Long taskId,
            Authentication authentication
    ) {

        String email = authentication.getName();

        taskService.deleteTask(taskId, email);

        return ResponseEntity.noContent().build();
    }


}
