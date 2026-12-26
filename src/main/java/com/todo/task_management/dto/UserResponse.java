package com.todo.task_management.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UserResponse {
    @NotNull
    Long id;

    @Size(max=100,message="Name cannot exceed 100 characters")
    @NotBlank(message = "Name is require")
    String name;

    @Email(message = "Invalid email format")
    @Size(max=150,message = "Email cannot exceed 150 characters")
    @NotBlank(message = "Email is required")
    String email;

    public UserResponse(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
