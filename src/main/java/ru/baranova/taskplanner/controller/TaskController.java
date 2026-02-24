package ru.baranova.taskplanner.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.baranova.taskplanner.dto.TaskCreateRequest;
import ru.baranova.taskplanner.dto.TaskResponse;
import ru.baranova.taskplanner.dto.TaskUpdateRequest;
import ru.baranova.taskplanner.dto.TaskUpdateStatusRequest;
import ru.baranova.taskplanner.service.TaskService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public TaskResponse createTask(@Valid @RequestBody TaskCreateRequest request) {
        return taskService.createTask(request);
    }

    @GetMapping("/{id}")
    public TaskResponse readTask(@PathVariable UUID id) {
        return taskService.readTask(id);
    }

    @GetMapping("/owner/{ownerId}")
    public List<TaskResponse> readAllTasksByOwnerId(@PathVariable UUID ownerId) {
        return taskService.readAllTasksByOwnerId(ownerId);
    }

    @GetMapping("/name/{name}")
    public List<TaskResponse> readTaskByName(@PathVariable String name) {
        return taskService.readTaskByName(name);
    }

    @PutMapping
    public TaskResponse updateTask(@Valid @RequestBody TaskUpdateRequest request) {
        return taskService.updateTask(request);
    }

    @PatchMapping("/status")
    public TaskResponse updateTaskStatus(@Valid @RequestBody TaskUpdateStatusRequest request) {
        return taskService.updateTaskStatus(request.id(), request.taskStatus());
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable UUID id) {
        taskService.deleteTask(id);
    }

    @DeleteMapping("/owner/{ownerId}")
    public void deleteAllTasksByOwnerId(@PathVariable UUID ownerId) {
        taskService.deleteAllTasksByOwnerId(ownerId);
    }

}
