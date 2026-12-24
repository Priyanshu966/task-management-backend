package com.todo.task_management.enums;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum TaskStatus {
    PENDING,

    @JsonProperty("IN PROGRESS")
    IN_PROGRESS,

    COMPLETED
}
