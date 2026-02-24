package ru.baranova.taskplanner.domain.listener;

import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import ru.baranova.taskplanner.domain.TaskEntity;
import ru.baranova.taskplanner.model.TaskStatus;

import java.time.LocalDateTime;

public class TaskListener {

    @PrePersist
    public void onCreate(TaskEntity entity) {
        entity.setTaskStatus(TaskStatus.ACTIVE);
        entity.setCreatedLocalDateTime(LocalDateTime.now());
    }

    @PreUpdate
    public void onUpdate(TaskEntity entity) {
        entity.setUpdatedLocalDateTime(LocalDateTime.now());
    }

}
