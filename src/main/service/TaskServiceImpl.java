package com.somnath.taskflow.service;

import com.somnath.taskflow.dto.TaskRequest;
import com.somnath.taskflow.dto.TaskResponse;
import com.somnath.taskflow.exception.AlreadyExistsException;
import com.somnath.taskflow.exception.ResourceNotFoundException;
import com.somnath.taskflow.model.Task;
import com.somnath.taskflow.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    @Override
    public TaskResponse createTask(TaskRequest request) {
        String normalizedTitle = request.getTitle().trim();
        if (taskRepository.existsByTitleIgnoreCaseAndIsDeleteFalse(normalizedTitle)) {
            throw new AlreadyExistsException("Task already exists with title: " + normalizedTitle);
        }

        Task task = Task.builder()
                .title(normalizedTitle)
                .description(request.getDescription())
                .completed(Boolean.TRUE.equals(request.getCompleted()))
                .isDelete(false)
                .build();

        return toResponse(taskRepository.save(task));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponse> getAllTasks() {
        return taskRepository.findByIsDeleteFalse()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TaskResponse getTaskById(Long taskId) {
        Task task = findActiveTask(taskId);
        return toResponse(task);
    }

    @Override
    public TaskResponse updateTask(Long taskId, TaskRequest request) {
        Task task = findActiveTask(taskId);
        String normalizedTitle = request.getTitle().trim();

        if (taskRepository.existsByTitleIgnoreCaseAndTaskIdNot(normalizedTitle, taskId)) {
            throw new AlreadyExistsException("Task already exists with title: " + normalizedTitle);
        }

        task.setTitle(normalizedTitle);
        task.setDescription(request.getDescription());
        if (request.getCompleted() != null) {
            task.setCompleted(request.getCompleted());
        }

        return toResponse(taskRepository.save(task));
    }

    @Override
    public void deleteTask(Long taskId) {
        Task task = findActiveTask(taskId);
        task.setIsDelete(true);
        taskRepository.save(task);
    }

    private Task findActiveTask(Long taskId) {
        return taskRepository.findByTaskIdAndIsDeleteFalse(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));
    }

    private TaskResponse toResponse(Task task) {
        return TaskResponse.builder()
                .taskId(task.getTaskId())
                .title(task.getTitle())
                .description(task.getDescription())
                .completed(task.getCompleted())
                .createdAt(task.getCreatedAt())
                .updatedAt(task.getUpdatedAt())
                .build();
    }
}