package com.SpringUserManagementSystem.controller;

import com.SpringUserManagementSystem.entity.Task;
import com.SpringUserManagementSystem.entity.User;
import com.SpringUserManagementSystem.repository.TaskRepository;
import com.SpringUserManagementSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/assignTask/{userId}")
    public Task assignTask(@PathVariable Long userId,
                           @RequestBody Task task) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        task.setAssignedUser(user);
        task.setStatus("Pending");

        return taskRepository.save(task);
    }

    @DeleteMapping("/deleteTask/{id}")
    public String deleteTask(@PathVariable Long id) {

        taskRepository.deleteById(id);
        return "Task Deleted Successfully";
    }
}


