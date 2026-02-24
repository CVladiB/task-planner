package ru.baranova.taskplanner.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.baranova.taskplanner.service.TaskExecutionService;
import ru.baranova.taskplanner.service.TaskService;

import java.util.UUID;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskExecutionController {

    private final TaskService taskService;
    private final TaskExecutionService taskExecutionService;

    @PostMapping("/{taskId}/execute")
    public void executeTask(@PathVariable UUID taskId) {
        taskExecutionService.executeTask(taskService.getTaskEntity(taskId));
    }

}
