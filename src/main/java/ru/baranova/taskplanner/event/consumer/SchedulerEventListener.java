package ru.baranova.taskplanner.event.consumer;

import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import ru.baranova.taskplanner.event.dto.TaskStartCronEventDto;
import ru.baranova.taskplanner.scheduler.SchedulerService;

@Component
@RequiredArgsConstructor
public class SchedulerEventListener {

    private final SchedulerService schedulerService;

    @EventListener
    public void handleTaskEvent(TaskStartCronEventDto event) {
        schedulerService.startScheduleTask(event.taskId(), event.cronExpression());
    }
}
