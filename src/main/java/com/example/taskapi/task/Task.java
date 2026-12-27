package com.example.taskapi.task;

import java.util.UUID;

public record Task(UUID id, String title, String description, boolean completed) {
}
