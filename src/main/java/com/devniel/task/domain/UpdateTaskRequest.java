package com.devniel.task.domain;

import com.devniel.task.domain.entity.TaskPriority;
import com.devniel.task.domain.entity.TaskStatus;

import java.time.LocalDate;

public record UpdateTaskRequest(
    String title,
    String description,
    LocalDate dueDate,
    TaskStatus status,
    TaskPriority priority
) {
}
