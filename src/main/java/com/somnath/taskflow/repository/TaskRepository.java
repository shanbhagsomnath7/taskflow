package com.somnath.taskflow.repository;

import com.somnath.taskflow.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByIsDeleteFalse();
    Optional<Task> findByTaskIdAndIsDeleteFalse(Long taskId);
    boolean existsByTitleIgnoreCaseAndIsDeleteFalse(String title);
    boolean existsByTitleIgnoreCaseAndTaskIdNot(String title, Long taskId);
}