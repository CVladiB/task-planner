package ru.baranova.taskplanner.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record TaskExecutionRuleUpdateStatusActiveRequest(
        @NotNull(message = "Идентификатор не может быть пустым")
        UUID id,
        boolean isStatusActive) {
}
