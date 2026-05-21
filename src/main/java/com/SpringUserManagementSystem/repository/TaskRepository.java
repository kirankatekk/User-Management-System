package com.SpringUserManagementSystem.repository;


import com.SpringUserManagementSystem.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.List;

public interface TaskRepository extends
        JpaRepository<Task, Long>,
        PagingAndSortingRepository<Task, Long> {

    java.util.List<Task> findByTitleContaining(String keyword);

    List<Task> findByAssignedUserId(Long userId);

    List<Task> findByAssignedUserUsername(String username);
}