package ru.baranova.taskplanner.dto;

import ru.baranova.taskplanner.model.TypeOfConditionExecution;

import java.util.UUID;

public record TaskExecutionRuleResponse(
        UUID id,
        TypeOfConditionExecution typeOfConditionExecution,
        String scheduleData,
        boolean isStatusActive
) {
}
