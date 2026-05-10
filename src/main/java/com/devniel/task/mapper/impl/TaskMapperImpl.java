package com.devniel.task.mapper.impl;

import com.devniel.task.domain.CreateTaskRequest;
import com.devniel.task.domain.UpdateTaskRequest;
import com.devniel.task.domain.dto.CreateTaskRequestDto;
import com.devniel.task.domain.dto.TaskDto;
import com.devniel.task.domain.dto.UpdateTaskRequestDto;
import com.devniel.task.domain.entity.Task;
import com.devniel.task.mapper.TaskMapper;
import org.springframework.stereotype.Component;

@Component
public class TaskMapperImpl implements TaskMapper {
    @Override
    public CreateTaskRequest fromDto(CreateTaskRequestDto dto) {
        return new CreateTaskRequest(
            dto.title(),
            dto.description(),
            dto.dueDate(),
            dto.priority()
        );
    }

    @Override
    public UpdateTaskRequest fromDto(UpdateTaskRequestDto dto) {
        return new UpdateTaskRequest(
            dto.title(),
            dto.description(),
            dto.dueDate(),
            dto.status(),
            dto.priority()
        );
    }

    @Override
    public TaskDto toDto(Task task) {
        return new TaskDto(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.getDueDate(),
            task.getPriority(),
            task.getStatus()
        );
    }
}
