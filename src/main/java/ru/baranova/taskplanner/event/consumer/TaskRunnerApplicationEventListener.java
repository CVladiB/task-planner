package ru.baranova.taskplanner.event.consumer;

import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import ru.baranova.taskplanner.event.dto.TaskEndCronEventDto;
import ru.baranova.taskplanner.event.dto.TaskStartCronEventDto;
import ru.baranova.taskplanner.scheduler.SchedulerService;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class TaskRunnerApplicationEventListener {

    private final SchedulerService schedulerService;

    @EventListener
    public void handleTaskStartCronEvent(TaskStartCronEventDto event) {
        Optional.ofNullable(event)
                .ifPresent(taskEvent -> schedulerService.startScheduleTask(
                                taskEvent.taskId(),
                                taskEvent.cronExpression()
                        )
                );
    }

    @EventListener
    public void handleTaskCreatedEntityEvent(TaskEndCronEventDto event) {
        Optional.ofNullable(event)
                .map(TaskEndCronEventDto::taskId)
                .ifPresent(schedulerService::cancelScheduleTask);
    }

}
