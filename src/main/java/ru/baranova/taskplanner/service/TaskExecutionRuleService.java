package ru.baranova.taskplanner.service;

import org.springframework.transaction.annotation.Transactional;
import ru.baranova.taskplanner.domain.TaskEntity;
import ru.baranova.taskplanner.domain.TaskExecutionRuleEntity;
import ru.baranova.taskplanner.dto.TaskExecutionRuleCreateRequest;
import ru.baranova.taskplanner.dto.TaskExecutionRuleResponse;
import ru.baranova.taskplanner.dto.TaskExecutionRuleUpdateRequest;

import java.util.List;
import java.util.UUID;

public interface TaskExecutionRuleService {

    @Transactional
    TaskExecutionRuleResponse createTaskExecutionRule(TaskExecutionRuleCreateRequest request);

    @Transactional(readOnly = true)
    TaskExecutionRuleResponse readTaskExecutionRule(UUID id);

    @Transactional(readOnly = true)
    List<TaskExecutionRuleResponse> readAllTaskExecutionRuleByTaskId(UUID taskId);

    @Transactional
    TaskExecutionRuleResponse updateTaskExecutionRule(TaskExecutionRuleUpdateRequest request);

    @Transactional
    TaskExecutionRuleResponse updateTaskExecutionRuleStatusActive(UUID id, boolean isStatusActive);

    @Transactional
    void deleteTaskExecutionRule(UUID id);

    List<TaskExecutionRuleEntity> mergeTaskExecutionRules(TaskEntity taskEntity,
                                                          List<TaskExecutionRuleUpdateRequest> taskExecutionRuleList);

}
