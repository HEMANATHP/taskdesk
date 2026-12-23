package com.taskdesk.repository;

import com.taskdesk.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task,Long> {
     List<Task> findByCompleted(boolean Completed);
     List<Task> findByTitleContainingIgnoreCase(String title);
     List<Task> findByCompletedOrderByTitleAsc(boolean Completed);
}
