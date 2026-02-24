package ru.baranova.taskplanner.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.baranova.taskplanner.dto.TaskExecutionHistoryResponse;
import ru.baranova.taskplanner.service.TaskExecutionHistoryService;

import java.util.UUID;

@RestController
@RequestMapping("/tasks/history")
@RequiredArgsConstructor
public class TaskExecutionHistoryController {

    private final TaskExecutionHistoryService taskExecutionHistoryService;

    @GetMapping("/task/{taskId}")
    public Page<TaskExecutionHistoryResponse> readAllTaskExecutionHistoryByTaskId(@PathVariable UUID taskId,
                                                                                  @PageableDefault Pageable pageable) {
        return taskExecutionHistoryService.readAllTaskExecutionHistoryByTaskId(taskId, pageable);
    }
}
