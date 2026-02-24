package ru.baranova.taskplanner.factory;

import ru.baranova.taskplanner.domain.TaskEntity;
import ru.baranova.taskplanner.domain.TaskExecutionRuleEntity;
import ru.baranova.taskplanner.dto.TaskCreateRequest;
import ru.baranova.taskplanner.dto.TaskExecutionHistoryResponse;
import ru.baranova.taskplanner.dto.TaskExecutionRuleResponse;
import ru.baranova.taskplanner.dto.TaskResponse;

import java.util.*;

public class TaskFactory {

    private TaskFactory() {
        throw new NoSuchElementException("Not implemented");
    }

    public static TaskResponse toDto(TaskEntity entity) {
        List<TaskExecutionRuleResponse> executionRuleList = entity.getExecutionRuleList().stream()
                .map(TaskExecutionRuleFactory::toDto)
                .toList();

        List<TaskExecutionHistoryResponse> executionHistoryList = entity.getExecutionHistoryList()
                .stream()
                .map(TaskExecutionHistoryFactory::toDto)
                .toList();

        return new TaskResponse(entity.getId(),
                entity.getName(),
                entity.getDescription(),
                entity.getOwnerId(),
                entity.getExecutionStrategy(),
                entity.getTaskType(),
                entity.getTaskStatus(),
                entity.getPayload(),
                executionRuleList,
                executionHistoryList,
                entity.getCreatedLocalDateTime(),
                entity.getUpdatedLocalDateTime());
    }

    public static TaskEntity fromDto(TaskCreateRequest dto) {
        TaskEntity entity = new TaskEntity();
        entity.setName(dto.name());
        entity.setDescription(dto.description());
        entity.setOwnerId(dto.ownerId());
        entity.setExecutionStrategy(dto.executionStrategy());
        entity.setTaskType(dto.taskType());
        entity.setPayload(dto.payload());

        List<TaskExecutionRuleEntity> taskExecutionRuleEntityList = Optional.ofNullable(dto.taskExecutionRuleList())
                .orElse(Collections.emptyList())
                .stream()
                .map(TaskExecutionRuleFactory::fromDto)
                .toList();
        taskExecutionRuleEntityList.forEach(rule -> rule.setTask(entity));
        entity.setExecutionRuleList(new ArrayList<>(taskExecutionRuleEntityList));

        return entity;
    }

}
