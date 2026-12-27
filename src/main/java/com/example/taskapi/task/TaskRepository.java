package com.example.taskapi.task;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class TaskRepository {

    private final ConcurrentHashMap<UUID, Task> tasks = new ConcurrentHashMap<>();

    public List<Task> findAll() {
        return List.copyOf(tasks.values());
    }

    public Optional<Task> findById(UUID id) {
        return Optional.ofNullable(tasks.get(id));
    }

    public Task save(Task task) {
        tasks.put(task.id(), task);
        return task;
    }

    public Optional<Task> update(UUID id, TaskRequest request) {
        return Optional.ofNullable(tasks.computeIfPresent(id,
                (taskId, existing) -> new Task(taskId, request.title(), request.description(), request.completed())));
    }

    public boolean deleteById(UUID id) {
        return tasks.remove(id) != null;
    }

    public void deleteAll() {
        tasks.clear();
    }
}
