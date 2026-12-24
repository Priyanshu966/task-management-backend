package com.todo.task_management.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserRequest {
    @Size(max=100,message="Name cannot exceed 100 characters")
    @NotBlank(message = "Name is require")
    String name;

    @Email(message = "Invalid email format")
    @Size(max=150,message = "Email cannot exceed 150 characters")
    @NotBlank(message = "Email is required")
    String email;

    @Size(min=8,max=100,message = "Password must be between 8 and 100 characters")
    @NotBlank(message = "Password is required")
    String password;
}
