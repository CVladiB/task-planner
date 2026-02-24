package ru.baranova.taskplanner.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import ru.baranova.taskplanner.model.ExecutionStrategy;
import ru.baranova.taskplanner.model.TaskType;

import java.util.List;
import java.util.UUID;

public record TaskCreateRequest(
        @NotBlank(message = "Наименование задачи не может быть пустым")
        String name,
        String description,
        @NotNull(message = "Владелец задачи не может быть пустым")
        UUID ownerId,
        @NotNull(message = "Стратегия выполнения задачи не может быть пустой")
        ExecutionStrategy executionStrategy,
        @NotNull(message = "Тип задачи не может быть пустым")
        TaskType taskType,
        String payload,
        @NotEmpty(message = "Правило выполнения задачи не может быть пустым")
        List<TaskExecutionRuleCreateRequest> taskExecutionRuleList
) {
}
