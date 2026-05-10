package com.devniel.task.service;

import com.devniel.task.domain.CreateTaskRequest;
import com.devniel.task.domain.UpdateTaskRequest;
import com.devniel.task.domain.entity.Task;

import java.util.List;
import java.util.UUID;

public interface TaskService {
    Task createTask(CreateTaskRequest request);
    List<Task> listTasks();

    Task getTaskById(UUID uuid);

    Task updateTask(UUID taskId, UpdateTaskRequest request);

    void deleteTask(UUID taskId);
}
