package com.todo.task_management.dto;

import com.todo.task_management.enums.Category;
import com.todo.task_management.enums.Priority;
import com.todo.task_management.enums.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class TaskRequest {
    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title cannot exceed 255 characters")
    String title;

    String description;

    Priority priority;

    Category category;

    TaskStatus status;

    LocalDate dueDate;
}
