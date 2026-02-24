package ru.baranova.taskplanner.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.baranova.taskplanner.domain.TaskEntity;
import ru.baranova.taskplanner.domain.TaskExecutionHistoryEntity;
import ru.baranova.taskplanner.dto.TaskExecutionHistoryResponse;
import ru.baranova.taskplanner.exception.TaskExecutionHistoryNotFoundException;
import ru.baranova.taskplanner.factory.TaskExecutionHistoryFactory;
import ru.baranova.taskplanner.model.ExecutionStatus;
import ru.baranova.taskplanner.repository.TaskExecutionHistoryRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskExecutionHistoryServiceImpl implements TaskExecutionHistoryService {

    private final TaskExecutionHistoryRepository repository;

    @Override
    @Transactional
    public TaskExecutionHistoryResponse createStartTaskExecutionHistory(TaskEntity taskEntity) {
        TaskExecutionHistoryEntity entity = new TaskExecutionHistoryEntity();
        entity.setTask(taskEntity);
        return TaskExecutionHistoryFactory.toDto(saveEntity(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TaskExecutionHistoryResponse> readAllTaskExecutionHistoryByTaskId(UUID taskId, Pageable pageable) {
        return getAllEntityByTaskId(taskId, pageable)
                .map(TaskExecutionHistoryFactory::toDto);
    }

    @Override
    @Transactional
    public TaskExecutionHistoryResponse updateTaskExecutionHistoryToFinish(UUID id, String successResult) {
        return updateTaskExecutionHistoryToFinish(id, ExecutionStatus.SUCCESS, successResult);
    }

    @Override
    @Transactional
    public TaskExecutionHistoryResponse updateTaskExecutionHistoryToFinish(UUID id, Throwable exception) {
        return updateTaskExecutionHistoryToFinish(id, ExecutionStatus.FAILED, exception.getMessage());
    }

    private TaskExecutionHistoryEntity saveEntity(TaskExecutionHistoryEntity entity) {
        return repository.save(entity);
    }

    private Page<TaskExecutionHistoryEntity> getAllEntityByTaskId(UUID taskId, Pageable pageable) {
        return repository.findAllByTaskId(taskId, pageable);
    }

    private TaskExecutionHistoryResponse updateTaskExecutionHistoryToFinish(UUID id,
                                                                            ExecutionStatus status,
                                                                            String result) {
        TaskExecutionHistoryEntity entity = getEntityById(id);
        entity.setExecutionStatus(status);
        entity.setResult(result);
        return TaskExecutionHistoryFactory.toDto(saveEntity(entity));
    }

    private TaskExecutionHistoryEntity getEntityById(UUID id) {
        return repository.findById(id)
                .orElseThrow(TaskExecutionHistoryNotFoundException::new);
    }

}
