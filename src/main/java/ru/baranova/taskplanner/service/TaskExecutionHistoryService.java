package ru.baranova.taskplanner.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import ru.baranova.taskplanner.domain.TaskEntity;
import ru.baranova.taskplanner.dto.TaskExecutionHistoryResponse;

import java.util.UUID;

public interface TaskExecutionHistoryService {

    @Transactional
    TaskExecutionHistoryResponse createStartTaskExecutionHistory(TaskEntity taskEntity);

    @Transactional(readOnly = true)
    Page<TaskExecutionHistoryResponse> readAllTaskExecutionHistoryByTaskId(UUID taskId, Pageable pageable);

    @Transactional
    TaskExecutionHistoryResponse updateTaskExecutionHistoryToFinish(UUID id, String successResult);

    @Transactional
    TaskExecutionHistoryResponse updateTaskExecutionHistoryToFinish(UUID id, Throwable exception);

}
