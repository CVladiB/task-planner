package ru.baranova.taskplanner.event.dto;

import java.util.UUID;

public record TaskEndCronEventDto(
        UUID taskId
) {
}
