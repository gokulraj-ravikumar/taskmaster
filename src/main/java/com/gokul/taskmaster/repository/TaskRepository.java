package com.gokul.taskmaster.repository;

import com.gokul.taskmaster.entity.Task;
import com.gokul.taskmaster.entity.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUserId(Long userId);

    // Filter by status
    List<Task> findByUserIdAndStatus(Long userId, TaskStatus status);

    // Search by keyword in title OR description
    @Query("SELECT t FROM Task t WHERE t.user.id = :userId AND (LOWER(t.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(t.description) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Task> searchMyTasks(@Param("userId") Long userId, @Param("keyword") String keyword);
}
