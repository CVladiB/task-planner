package ru.baranova.taskplanner.dto;

import ru.baranova.taskplanner.model.ExecutionStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record TaskExecutionHistoryResponse(
        UUID id,
        ExecutionStatus executionStatus,
        LocalDateTime startedLocalDateTime,
        LocalDateTime finishedLocalDateTime,
        String result
) {
}
