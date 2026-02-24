package ru.baranova.taskplanner.dto;

import jakarta.validation.constraints.NotNull;
import ru.baranova.taskplanner.model.ExecutionStrategy;
import ru.baranova.taskplanner.model.TaskStatus;
import ru.baranova.taskplanner.model.TaskType;

import java.util.List;
import java.util.UUID;

public record TaskUpdateRequest(
        @NotNull(message = "Идентификатор не может быть пустым")
        UUID id,
        String name,
        String description,
        ExecutionStrategy executionStrategy,
        TaskType taskType,
        TaskStatus taskStatus,
        String payload,
        List<TaskExecutionRuleUpdateRequest> taskExecutionRuleList
) {
}
