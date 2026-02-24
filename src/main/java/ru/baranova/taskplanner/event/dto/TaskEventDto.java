package ru.baranova.taskplanner.event.dto;

import java.util.UUID;

public record TaskEventDto(
        UUID taskId
) {
}
