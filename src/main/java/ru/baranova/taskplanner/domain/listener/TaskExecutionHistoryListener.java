package ru.baranova.taskplanner.domain.listener;

import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import ru.baranova.taskplanner.domain.TaskExecutionHistoryEntity;
import ru.baranova.taskplanner.model.ExecutionStatus;

import java.time.LocalDateTime;

public class TaskExecutionHistoryListener {

    @PrePersist
    public void onCreate(TaskExecutionHistoryEntity entity) {
        entity.setExecutionStatus(ExecutionStatus.RUNNING);
        entity.setStartedLocalDateTime(LocalDateTime.now());
    }

    @PreUpdate
    public void onUpdate(TaskExecutionHistoryEntity entity) {
        entity.setFinishedLocalDateTime(LocalDateTime.now());
    }

}
