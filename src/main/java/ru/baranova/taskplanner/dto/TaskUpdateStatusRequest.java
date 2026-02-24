package ru.baranova.taskplanner.dto;

import jakarta.validation.constraints.NotNull;
import ru.baranova.taskplanner.model.TaskStatus;

import java.util.UUID;

public record TaskUpdateStatusRequest(
        @NotNull(message = "Идентификатор не может быть пустым")
        UUID id,
        @NotNull(message = "Статус не может быть пустым")
        TaskStatus taskStatus
) {
}
