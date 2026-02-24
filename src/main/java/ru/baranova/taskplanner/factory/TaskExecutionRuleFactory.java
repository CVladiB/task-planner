package ru.baranova.taskplanner.factory;

import ru.baranova.taskplanner.domain.TaskExecutionRuleEntity;
import ru.baranova.taskplanner.dto.TaskExecutionRuleCreateRequest;
import ru.baranova.taskplanner.dto.TaskExecutionRuleResponse;

import java.util.NoSuchElementException;

public class TaskExecutionRuleFactory {

    private TaskExecutionRuleFactory() {
        throw new NoSuchElementException("Not implemented");
    }

    public static TaskExecutionRuleResponse toDto(TaskExecutionRuleEntity entity) {
        return new TaskExecutionRuleResponse(entity.getId(),
                entity.getTypeOfConditionExecution(),
                entity.getScheduleData(),
                entity.isStatusActive());
    }

    public static TaskExecutionRuleEntity fromDto(TaskExecutionRuleCreateRequest dto) {
        TaskExecutionRuleEntity entity = new TaskExecutionRuleEntity();
        entity.setTypeOfConditionExecution(dto.typeOfConditionExecution());
        entity.setScheduleData(dto.scheduleData());
        return entity;
    }

}
