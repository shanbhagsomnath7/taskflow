package com.somnath.taskflow.service;

import com.somnath.taskflow.dto.TaskRequest;
import com.somnath.taskflow.dto.TaskResponse;

import java.util.List;

public interface TaskService {
    TaskResponse createTask(TaskRequest request);
    List<TaskResponse> getAllTasks();
    TaskResponse getTaskById(Long taskId);
    TaskResponse updateTask(Long taskId, TaskRequest request);
    void deleteTask(Long taskId);
}