package ru.baranova.taskplanner.scheduler;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Service;
import ru.baranova.taskplanner.service.TaskExecutionService;
import ru.baranova.taskplanner.service.TaskService;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;

@Service
@RequiredArgsConstructor
public class SchedulerServiceImpl implements SchedulerService {

    private final TaskService taskService;
    private final ThreadPoolTaskScheduler scheduler;
    private final TaskExecutionService taskExecutionService;

    private final Map<UUID, ScheduledFuture<?>> scheduledTasks = new ConcurrentHashMap<>();

    @Override
    public void startScheduleTask(UUID taskId, String cronExpression) {
        cancelScheduleTask(taskId);

        Runnable taskRunnable = () -> taskExecutionService.executeTask(taskService.getTaskEntity(taskId));
        ScheduledFuture<?> future = scheduler.schedule(taskRunnable, new CronTrigger(cronExpression));

        scheduledTasks.put(taskId, future);
    }

    @Override
    public void cancelScheduleTask(UUID taskId) {
        ScheduledFuture<?> future = scheduledTasks.remove(taskId);
        if (future != null) {
            future.cancel(true);
        }
    }
}
