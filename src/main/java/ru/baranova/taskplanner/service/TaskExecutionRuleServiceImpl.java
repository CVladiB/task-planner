package ru.baranova.taskplanner.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.baranova.taskplanner.domain.TaskEntity;
import ru.baranova.taskplanner.domain.TaskExecutionRuleEntity;
import ru.baranova.taskplanner.dto.TaskExecutionRuleCreateRequest;
import ru.baranova.taskplanner.dto.TaskExecutionRuleResponse;
import ru.baranova.taskplanner.dto.TaskExecutionRuleUpdateRequest;
import ru.baranova.taskplanner.exception.TaskExecutionRuleNotFoundException;
import ru.baranova.taskplanner.exception.TaskExecutionRuleTheOnlyOneException;
import ru.baranova.taskplanner.factory.TaskExecutionRuleFactory;
import ru.baranova.taskplanner.repository.TaskExecutionRuleRepository;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskExecutionRuleServiceImpl implements TaskExecutionRuleService {

    private final TaskExecutionRuleRepository repository;

    @Override
    @Transactional
    public TaskExecutionRuleResponse createTaskExecutionRule(TaskExecutionRuleCreateRequest request) {
        TaskExecutionRuleEntity entity = TaskExecutionRuleFactory.fromDto(request);

        return TaskExecutionRuleFactory.toDto(saveEntity(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public TaskExecutionRuleResponse readTaskExecutionRule(UUID id) {
        return TaskExecutionRuleFactory.toDto(getEntityById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskExecutionRuleResponse> readAllTaskExecutionRuleByTaskId(UUID taskId) {
        return getAllEntityByTaskId(taskId).stream()
                .map(TaskExecutionRuleFactory::toDto)
                .toList();
    }

    @Override
    @Transactional
    public TaskExecutionRuleResponse updateTaskExecutionRule(TaskExecutionRuleUpdateRequest request) {
        TaskExecutionRuleEntity entity = getEntityById(request.id());

        resolveFieldsBeforeUpdate(request, entity);

        return TaskExecutionRuleFactory.toDto(saveEntity(entity));
    }

    @Override
    @Transactional
    public TaskExecutionRuleResponse updateTaskExecutionRuleStatusActive(UUID id, boolean isStatusActive) {
        TaskExecutionRuleEntity taskScheduleEntity = getEntityById(id);

        taskScheduleEntity.setStatusActive(isStatusActive);

        return TaskExecutionRuleFactory.toDto(saveEntity(taskScheduleEntity));
    }

    @Override
    @Transactional
    public void deleteTaskExecutionRule(UUID id) {
        TaskExecutionRuleEntity entity = getEntityById(id);

        validateBeforeDelete(entity);

        deleteEntity(entity);
    }

    @Override
    public List<TaskExecutionRuleEntity> mergeTaskExecutionRules(
            TaskEntity taskEntity,
            List<TaskExecutionRuleUpdateRequest> taskExecutionRuleList
    ) {
        List<TaskExecutionRuleEntity> taskEntityExecutionRuleList = taskEntity.getExecutionRuleList();

        Map<UUID, TaskExecutionRuleEntity> idEntityMap = taskEntityExecutionRuleList.stream()
                .collect(Collectors.toMap(TaskExecutionRuleEntity::getId, rule -> rule));

        List<TaskExecutionRuleEntity> mergeResult = new ArrayList<>();

        for (TaskExecutionRuleUpdateRequest dto : taskExecutionRuleList) {
            if (dto.id() != null && idEntityMap.containsKey(dto.id())) {
                TaskExecutionRuleEntity entity = idEntityMap.get(dto.id());
                resolveFieldsBeforeUpdate(dto, entity);
                mergeResult.add(entity);
                idEntityMap.remove(dto.id());
            } else {
                throw new TaskExecutionRuleNotFoundException();
            }
        }

        return mergeResult;
    }

    private void deleteEntity(TaskExecutionRuleEntity entity) {
        repository.delete(entity);
    }

    private void validateBeforeDelete(TaskExecutionRuleEntity entity) {
        long countTaskExecutionRuleOnTaskByTaskId = repository.countByTaskId(entity.getTask().getId());
        if (countTaskExecutionRuleOnTaskByTaskId == 1) {
            throw new TaskExecutionRuleTheOnlyOneException();
        }
    }

    private void resolveFieldsBeforeUpdate(TaskExecutionRuleUpdateRequest request,
                                           TaskExecutionRuleEntity entity) {
        Optional.ofNullable(request.typeOfConditionExecution())
                .ifPresent(entity::setTypeOfConditionExecution);
        Optional.ofNullable(request.scheduleData())
                .ifPresent(entity::setScheduleData);
        Optional.ofNullable(request.isStatusActive())
                .ifPresent(entity::setStatusActive);
    }


    private TaskExecutionRuleEntity saveEntity(TaskExecutionRuleEntity entity) {
        return repository.save(entity);
    }

    private TaskExecutionRuleEntity getEntityById(UUID id) {
        return repository.findById(id)
                .orElseThrow(TaskExecutionRuleNotFoundException::new);
    }

    private List<TaskExecutionRuleEntity> getAllEntityByTaskId(UUID taskId) {
        List<TaskExecutionRuleEntity> executionRuleEntityList = repository.readAllByTaskId(taskId);

        if (executionRuleEntityList.isEmpty()) {
            throw new TaskExecutionRuleNotFoundException();
        }

        return executionRuleEntityList;
    }
}
