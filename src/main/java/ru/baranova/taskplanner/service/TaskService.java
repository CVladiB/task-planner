package ru.baranova.taskplanner.service;

import org.springframework.transaction.annotation.Transactional;
import ru.baranova.taskplanner.domain.TaskEntity;
import ru.baranova.taskplanner.dto.TaskCreateRequest;
import ru.baranova.taskplanner.dto.TaskResponse;
import ru.baranova.taskplanner.dto.TaskUpdateRequest;
import ru.baranova.taskplanner.model.TaskStatus;

import java.util.List;
import java.util.UUID;

public interface TaskService {

    @Transactional
    TaskResponse createTask(TaskCreateRequest request);

    @Transactional(readOnly = true)
    TaskResponse readTask(UUID id);

    @Transactional(readOnly = true)
    List<TaskResponse> readAllTasksByOwnerId(UUID ownerId);

    @Transactional(readOnly = true)
    List<TaskResponse> readTaskByName(String name);

    @Transactional
    TaskResponse updateTask(TaskUpdateRequest request);

    @Transactional
    TaskResponse updateTaskStatus(UUID id, TaskStatus status);

    @Transactional
    void deleteTask(UUID id);

    @Transactional
    void deleteAllTasksByOwnerId(UUID ownerId);

    @Transactional(readOnly = true)
    TaskEntity getTaskEntity(UUID id);

}
