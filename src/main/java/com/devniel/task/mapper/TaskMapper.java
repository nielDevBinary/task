package com.devniel.task.mapper;

import com.devniel.task.domain.CreateTaskRequest;
import com.devniel.task.domain.UpdateTaskRequest;
import com.devniel.task.domain.dto.CreateTaskRequestDto;
import com.devniel.task.domain.dto.TaskDto;
import com.devniel.task.domain.dto.UpdateTaskRequestDto;
import com.devniel.task.domain.entity.Task;

public interface TaskMapper {

    CreateTaskRequest fromDto(CreateTaskRequestDto dto);
    UpdateTaskRequest fromDto(UpdateTaskRequestDto dto);
    TaskDto toDto(Task task);
}
