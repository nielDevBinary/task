package com.devniel.task.domain.dto;

import java.util.Map;

public record ValidationErrorDto(
    String message,
    Map<String, String> errors
) {
}
