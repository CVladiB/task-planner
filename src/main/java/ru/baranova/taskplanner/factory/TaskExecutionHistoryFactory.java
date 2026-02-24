package ru.baranova.taskplanner.factory;

import ru.baranova.taskplanner.domain.TaskExecutionHistoryEntity;
import ru.baranova.taskplanner.dto.TaskExecutionHistoryResponse;

import java.util.NoSuchElementException;

public class TaskExecutionHistoryFactory {

    private TaskExecutionHistoryFactory() {
        throw new NoSuchElementException("Not implemented");
    }

    public static TaskExecutionHistoryResponse toDto(TaskExecutionHistoryEntity entity) {
        return new TaskExecutionHistoryResponse(entity.getId(),
                entity.getExecutionStatus(),
                entity.getStartedLocalDateTime(),
                entity.getFinishedLocalDateTime(),
                entity.getResult());
    }

}
