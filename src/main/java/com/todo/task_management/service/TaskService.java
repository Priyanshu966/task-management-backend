package com.todo.task_management.service;

import com.todo.task_management.dao.TaskRepository;
import com.todo.task_management.dao.UserRepository;
import com.todo.task_management.dto.TaskRequest;
import com.todo.task_management.dto.TaskResponse;
import com.todo.task_management.entity.Task;
import com.todo.task_management.entity.User;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository,
                       UserRepository userRepository) {

        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    private TaskResponse toResponse(Task task) {

        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getPriority(),
                task.getCategory(),
                task.getStatus(),
                task.getDueDate(),
                task.getCreatedAt()
        );
    }

    public TaskResponse createTask(TaskRequest request, String email) {

        // 1. Find authenticated user
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // 2. Create Task entity
        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        if (request.getPriority() != null) {
            task.setPriority(request.getPriority());
        }

        if (request.getCategory() != null) {
            task.setCategory(request.getCategory());
        }

        if (request.getStatus() != null) {
            task.setStatus(request.getStatus());
        }
        task.setDueDate(request.getDueDate());

        // 3. Associate task with user
        task.setUser(user);

        // 4. Save task
        Task savedTask = taskRepository.save(task);

        // 5. Convert entity into response DTO
        return toResponse(savedTask);

    }



    @Transactional(readOnly = true)
    public List<TaskResponse> getAllTasks(String email) {

        // Find authenticated user
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // Retrieve user's tasks
        List<Task> tasks = taskRepository.findByUserId(user.getId());

        // Convert entities into DTOs
        return tasks.stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public TaskResponse updateTask(
            Long taskId,
            TaskRequest request,
            String email
    ) {

        // 1. Find authenticated user
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // 2. Find task belonging to this user
        Task task = taskRepository
                .findByIdAndUserId(taskId, user.getId())
                .orElseThrow(() ->
                        new RuntimeException("Task not found"));

        // 3. Update task fields
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority());
        task.setCategory(request.getCategory());
        task.setStatus(request.getStatus());
        task.setDueDate(request.getDueDate());

        // 4. Convert updated entity into response DTO
        return toResponse(task);
    }

    @Transactional
    public void deleteTask(Long taskId, String email) {

        // 1. Find authenticated user
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // 2. Delete task belonging to this user
        long deletedRows = taskRepository
                .deleteByIdAndUserId(taskId, user.getId());

        // 3. Check whether task existed
        if (deletedRows == 0) {
            throw new RuntimeException("Task not found");
        }
    }
}