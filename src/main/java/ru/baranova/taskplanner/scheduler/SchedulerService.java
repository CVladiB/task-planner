package ru.baranova.taskplanner.scheduler;

import java.util.UUID;

public interface SchedulerService {

    void startScheduleTask(UUID taskId, String cronExpression);

    void cancelScheduleTask(UUID taskId);
}
