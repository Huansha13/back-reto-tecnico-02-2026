package com.academy.universidad.dto;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.Map;

@Builder
public record ErrorResponseDto (
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String details,
        Map<String, String> fields
) {
}
