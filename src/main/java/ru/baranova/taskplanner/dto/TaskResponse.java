package ru.baranova.taskplanner.dto;

import ru.baranova.taskplanner.model.ExecutionStrategy;
import ru.baranova.taskplanner.model.TaskStatus;
import ru.baranova.taskplanner.model.TaskType;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record TaskResponse(
        UUID id,
        String name,
        String description,
        UUID ownerId,
        ExecutionStrategy executionStrategy,
        TaskType taskType,
        TaskStatus taskStatus,
        String payload,
        List<TaskExecutionRuleResponse> taskExecutionRuleList,
        List<TaskExecutionHistoryResponse> taskExecutionHistoryList,
        LocalDateTime createdLocalDateTime,
        LocalDateTime updatedLocalDateTime
) {
}