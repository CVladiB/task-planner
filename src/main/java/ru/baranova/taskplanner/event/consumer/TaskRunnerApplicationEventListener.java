package ru.baranova.taskplanner.event.consumer;

import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import ru.baranova.taskplanner.domain.TaskEntity;
import ru.baranova.taskplanner.event.dto.TaskEventDto;
import ru.baranova.taskplanner.service.TaskExecutionService;
import ru.baranova.taskplanner.service.TaskService;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class TaskRunnerApplicationEventListener {

    private final TaskExecutionService taskExecutionService;
    private final TaskService taskService;

    @EventListener
    public void handleTaskEvent(TaskEventDto event) {
        Optional.ofNullable(event)
                .map(TaskEventDto::taskId)
                .map(taskService::getTaskEntity)
                .ifPresent(taskExecutionService::executeTask);
    }

    @EventListener
    public void handleTaskCreatedEntityEvent(TaskEntity taskEntity) {
        Optional.ofNullable(taskEntity)
                .ifPresent(taskExecutionService::executeTask);
    }

}
