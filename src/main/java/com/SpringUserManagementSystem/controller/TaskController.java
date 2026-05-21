package com.SpringUserManagementSystem.controller;

import com.SpringUserManagementSystem.config.JwtUtil;
import com.SpringUserManagementSystem.entity.Task;
import com.SpringUserManagementSystem.repository.TaskRepository;
import com.SpringUserManagementSystem.repository.UserRepository;
import com.SpringUserManagementSystem.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/all")
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }


    @PreAuthorize("hasRole('USER')")
    @PutMapping("/update/{id}")
    public Task updateTask(@PathVariable Long id,
                           @RequestBody Task task) {

        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        existingTask.setStatus(task.getStatus());

        return taskRepository.save(existingTask);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/page")
    public Page<Task> getTasksWithPagination(
            @RequestParam int page,
            @RequestParam int size) {

        return taskRepository.findAll(PageRequest.of(page, size));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/sort")
    public List<Task> sortTasks() {
        return taskRepository.findAll(
                Sort.by(Sort.Direction.ASC, "title"));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/search")
    public List<Task> searchTask(
            @RequestParam String keyword) {

        return taskRepository.findByTitleContaining(keyword);
    }


    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/edit/{id}")
    public Task editTask(@PathVariable Long id,
                         @RequestBody Task task) {

        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setStatus(task.getStatus());

        return taskRepository.save(existingTask);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/user/{userId}")
    public List<Task> getTaskByUser(
            @PathVariable Long userId) {

        return taskRepository.findByAssignedUserId(userId);
    }


    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/add")
    public ResponseEntity<?> createTask(@RequestBody Task task) {

        try {

            Task savedTask = taskRepository.save(task);

            return new ResponseEntity<>(savedTask, HttpStatus.CREATED);

        } catch (Exception e) {

            return new ResponseEntity<>(e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Autowired
    private TaskService taskService;

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/assign/{taskId}/user/{userId}")
    public Task assignTask(@PathVariable Long taskId,
                           @PathVariable Long userId) {
        return taskService.assignTask(taskId, userId);
    }


    @GetMapping("/my-tasks")
    public List<Task> getMyTasks(Authentication authentication) {

        String username = authentication.getName();

        return taskService.getMyTasks(username);
    }


}