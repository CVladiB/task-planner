package ru.baranova.taskplanner.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.baranova.taskplanner.dto.TaskExecutionRuleCreateRequest;
import ru.baranova.taskplanner.dto.TaskExecutionRuleResponse;
import ru.baranova.taskplanner.dto.TaskExecutionRuleUpdateRequest;
import ru.baranova.taskplanner.dto.TaskExecutionRuleUpdateStatusActiveRequest;
import ru.baranova.taskplanner.service.TaskExecutionRuleService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tasks/rules")
@RequiredArgsConstructor
public class TaskExecutionRuleController {

    private final TaskExecutionRuleService taskExecutionRuleService;

    @PostMapping
    public TaskExecutionRuleResponse createTaskExecutionRule(@Valid @RequestBody TaskExecutionRuleCreateRequest request) {
        return taskExecutionRuleService.createTaskExecutionRule(request);
    }

    @GetMapping("/{id}")
    public TaskExecutionRuleResponse readTaskExecutionRule(@PathVariable UUID id) {
        return taskExecutionRuleService.readTaskExecutionRule(id);
    }

    @GetMapping("/task/{taskId}")
    public List<TaskExecutionRuleResponse> readAllTaskExecutionRuleByTaskId(@PathVariable UUID taskId) {
        return taskExecutionRuleService.readAllTaskExecutionRuleByTaskId(taskId);
    }

    @PutMapping
    public TaskExecutionRuleResponse updateTaskExecutionRule(@Valid @RequestBody TaskExecutionRuleUpdateRequest request) {
        return taskExecutionRuleService.updateTaskExecutionRule(request);
    }

    @PatchMapping("/status")
    public TaskExecutionRuleResponse updateTaskExecutionRuleStatusActive(
            @Valid @RequestBody TaskExecutionRuleUpdateStatusActiveRequest request
    ) {
        return taskExecutionRuleService.updateTaskExecutionRuleStatusActive(request.id(), request.isStatusActive());
    }

    @DeleteMapping("/{id}")
    public void deleteTaskExecutionRule(@PathVariable UUID id) {
        taskExecutionRuleService.deleteTaskExecutionRule(id);
    }
}
