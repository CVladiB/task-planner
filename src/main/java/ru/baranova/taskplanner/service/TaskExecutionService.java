package ru.baranova.taskplanner.service;

import ru.baranova.taskplanner.domain.TaskEntity;

public interface TaskExecutionService {

    void executeTask(TaskEntity task);

}
