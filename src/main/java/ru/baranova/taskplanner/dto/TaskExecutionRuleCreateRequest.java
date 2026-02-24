package ru.baranova.taskplanner.dto;

import jakarta.validation.constraints.NotNull;
import ru.baranova.taskplanner.model.TypeOfConditionExecution;

public record TaskExecutionRuleCreateRequest(
        @NotNull(message = "Тип условия выполнения задачи не может быть пустым")
        TypeOfConditionExecution typeOfConditionExecution,
        String scheduleData
) {
}
