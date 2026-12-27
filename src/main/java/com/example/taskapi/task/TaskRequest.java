package com.example.taskapi.task;

import jakarta.validation.constraints.NotBlank;

public record TaskRequest(
        @NotBlank String title,
        String description,
        boolean completed
) {
}
