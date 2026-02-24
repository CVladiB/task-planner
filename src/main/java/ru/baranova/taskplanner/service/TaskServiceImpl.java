package ru.baranova.taskplanner.service;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.baranova.taskplanner.domain.TaskEntity;
import ru.baranova.taskplanner.domain.TaskExecutionRuleEntity;
import ru.baranova.taskplanner.dto.TaskCreateRequest;
import ru.baranova.taskplanner.dto.TaskExecutionRuleCreateRequest;
import ru.baranova.taskplanner.dto.TaskResponse;
import ru.baranova.taskplanner.dto.TaskUpdateRequest;
import ru.baranova.taskplanner.event.dto.TaskEndCronEventDto;
import ru.baranova.taskplanner.event.dto.TaskStartCronEventDto;
import ru.baranova.taskplanner.exception.TaskNotFoundException;
import ru.baranova.taskplanner.exception.TypeOfConditionExecutionIncorrectNumberCronException;
import ru.baranova.taskplanner.factory.TaskFactory;
import ru.baranova.taskplanner.model.TaskStatus;
import ru.baranova.taskplanner.model.TypeOfConditionExecution;
import ru.baranova.taskplanner.repository.TaskRepository;
import ru.baranova.taskplanner.util.CronUtil;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repository;
    private final ApplicationEventPublisher publisher;
    private final TaskExecutionRuleService taskExecutionRuleService;

    @Override
    @Transactional
    public TaskResponse createTask(TaskCreateRequest request) {
        List<TaskExecutionRuleCreateRequest> cronTaskExecutionRule = request.taskExecutionRuleList().stream()
                .filter(rule -> rule.typeOfConditionExecution() == TypeOfConditionExecution.CRON)
                .toList();
        validateCronTaskExecutionRule(cronTaskExecutionRule);
        String cronExpression = null;
        if (!cronTaskExecutionRule.isEmpty()) {
            cronExpression = CronUtil.extractCron(cronTaskExecutionRule.getFirst().scheduleData());
        }

        TaskEntity savedEntity = saveEntity(TaskFactory.fromDto(request));

        publishEventAfterCreate(cronExpression, savedEntity);

        return TaskFactory.toDto(savedEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public TaskResponse readTask(UUID id) {
        return TaskFactory.toDto(getEntityWithExecutionRuleAndExecutionHistoryList(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponse> readAllTasksByOwnerId(UUID ownerId) {
        return getAllEntityByOwnerId(ownerId).stream()
                .map(TaskFactory::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponse> readTaskByName(String name) {
        return getAllEntityByName(name).stream()
                .map(TaskFactory::toDto)
                .toList();
    }

    @Override
    @Transactional
    public TaskResponse updateTask(TaskUpdateRequest request) {
        TaskEntity entity = getEntityWithExecutionRuleList(request.id());

        resolveFieldsBeforeUpdate(request, entity);

        return TaskFactory.toDto(saveEntity(entity));
    }

    @Override
    @Transactional
    public TaskResponse updateTaskStatus(UUID id, TaskStatus status) {
        TaskEntity entity = getEntityWithExecutionRuleList(id);

        entity.setTaskStatus(status);
        TaskEntity savedEntity = saveEntity(entity);

        if (TaskStatus.DISABLED.equals(status) || TaskStatus.PAUSED.equals(status)) {
            disableTaskExecutionRule(savedEntity);
            publishEventAfterChangeStatus(savedEntity);
        }
        if (TaskStatus.ACTIVE.equals(status)) {
            enableTaskExecutionRule(savedEntity);
        }

        return TaskFactory.toDto(savedEntity);
    }

    @Override
    @Transactional
    public void deleteTask(UUID id) {
        deleteEntity(getEntityById(id));
    }

    @Override
    @Transactional
    public void deleteAllTasksByOwnerId(UUID ownerId) {
        deleteAllEntity(getAllEntityByOwnerId(ownerId));
    }

    @Override
    @Transactional(readOnly = true)
    public TaskEntity getTaskEntity(UUID id) {
        return getEntityById(id);
    }

    private void deleteEntity(TaskEntity taskEntity) {
        repository.delete(taskEntity);
    }

    private void deleteAllEntity(List<TaskEntity> taskEntityList) {
        repository.deleteAll(taskEntityList);
    }

    private TaskEntity getEntityWithExecutionRuleAndExecutionHistoryList(UUID id) {
        return repository.findByIdWithExecutionRuleAndExecutionHistoryList(id)
                .orElseThrow(TaskNotFoundException::new);
    }

    private List<TaskEntity> getAllEntityByOwnerId(UUID ownerId) {
        List<TaskEntity> taskEntityList = repository.findAllByOwnerId(ownerId);

        if (taskEntityList.isEmpty()) {
            throw new TaskNotFoundException();
        }

        return taskEntityList;
    }

    private List<TaskEntity> getAllEntityByName(String name) {
        List<TaskEntity> taskEntityList = repository.findAllByName(name);

        if (taskEntityList.isEmpty()) {
            throw new TaskNotFoundException();
        }

        return taskEntityList;
    }

    private TaskEntity saveEntity(TaskEntity entity) {
        return repository.save(entity);
    }

    private void resolveFieldsBeforeUpdate(TaskUpdateRequest request,
                                           TaskEntity entity) {
        Optional.ofNullable(request.name())
                .ifPresent(entity::setName);
        Optional.ofNullable(request.description())
                .ifPresent(entity::setDescription);
        Optional.ofNullable(request.executionStrategy())
                .ifPresent(entity::setExecutionStrategy);
        Optional.ofNullable(request.taskType())
                .ifPresent(entity::setTaskType);
        Optional.ofNullable(request.payload())
                .ifPresent(entity::setPayload);
        if (request.taskExecutionRuleList() != null && !request.taskExecutionRuleList().isEmpty()) {
            List<TaskExecutionRuleEntity> updatedTaskExecutionRuleEntityList =
                    taskExecutionRuleService.mergeTaskExecutionRules(entity, request.taskExecutionRuleList());
            entity.getExecutionRuleList().clear();
            entity.getExecutionRuleList().addAll(updatedTaskExecutionRuleEntityList);
        }
    }

    private TaskEntity getEntityById(UUID id) {
        return repository.findById(id)
                .orElseThrow(TaskNotFoundException::new);
    }

    private TaskEntity getEntityWithExecutionRuleList(UUID id) {
        return repository.findByIdWithExecutionRuleList(id)
                .orElseThrow(TaskNotFoundException::new);
    }

    private void changeTaskExecutionRuleStatusActive(TaskEntity taskEntity,
                                                     Consumer<UUID> taskExecutionRuleStatusConsumer) {
        taskEntity.getExecutionRuleList()
                .stream()
                .map(TaskExecutionRuleEntity::getId)
                .forEach(taskExecutionRuleStatusConsumer);
    }

    private void disableTaskExecutionRule(TaskEntity taskEntity) {
        changeTaskExecutionRuleStatusActive(
                taskEntity,
                uuid -> taskExecutionRuleService.updateTaskExecutionRuleStatusActive(uuid, false));
    }

    private void enableTaskExecutionRule(TaskEntity taskEntity) {
        changeTaskExecutionRuleStatusActive(
                taskEntity,
                uuid -> taskExecutionRuleService.updateTaskExecutionRuleStatusActive(uuid, true));
    }

    private void publishEventAfterChangeStatus(TaskEntity savedEntity) {
        savedEntity.getExecutionRuleList().stream()
                .filter(rule ->
                        rule.getTypeOfConditionExecution() == TypeOfConditionExecution.CRON)
                .findFirst()
                .ifPresent(e ->
                        publisher.publishEvent(new TaskEndCronEventDto(savedEntity.getId())));
    }

    private void publishEventAfterCreate(String cronExpression, TaskEntity savedEntity) {
        Optional.ofNullable(cronExpression)
                .ifPresent(c -> publisher.publishEvent(new TaskStartCronEventDto(savedEntity.getId(), c)));
    }

    private void validateCronTaskExecutionRule(List<TaskExecutionRuleCreateRequest> cronTaskExecutionRule) {
        if (cronTaskExecutionRule.size() > 1) {
            throw new TypeOfConditionExecutionIncorrectNumberCronException();
        }
    }

}
