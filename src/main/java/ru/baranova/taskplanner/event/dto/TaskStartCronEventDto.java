package ru.baranova.taskplanner.event.dto;

import java.util.UUID;

public record TaskStartCronEventDto(
        UUID taskId,
        String cronExpression
) {
}
