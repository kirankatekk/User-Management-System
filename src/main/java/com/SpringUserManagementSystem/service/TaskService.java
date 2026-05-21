package com.SpringUserManagementSystem.service;
import com.SpringUserManagementSystem.entity.Task;
import com.SpringUserManagementSystem.entity.User;
import com.SpringUserManagementSystem.repository.TaskRepository;
import com.SpringUserManagementSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    public Task assignTask(Long taskId, Long userId) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        task.setAssignedUser(user);

        return taskRepository.save(task);
    }

    public List<Task> getMyTasks(String username) {

        return taskRepository.findByAssignedUserUsername(username);
    }
}