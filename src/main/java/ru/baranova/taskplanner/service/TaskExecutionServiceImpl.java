package ru.baranova.taskplanner.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.baranova.taskplanner.domain.TaskEntity;
import ru.baranova.taskplanner.dto.TaskExecutionHistoryResponse;
import ru.baranova.taskplanner.event.producer.TaskEventProducer;

@Slf4j
@Service
@RequiredArgsConstructor
public class TaskExecutionServiceImpl implements TaskExecutionService {

    private final TaskExecutionHistoryService executionService;
    private final TaskEventProducer taskEventProducer;

    @Override
    public void executeTask(TaskEntity task) {
        TaskExecutionHistoryResponse taskExecutionHistoryObject =
                executionService.createStartTaskExecutionHistory(task);
        try {
            switch (task.getExecutionStrategy()) {
                case SYNC -> runSync(task);
                case ASYNC -> runAsync(task);
                case SEQUENTIAL -> runSequential(task);
                case DEPENDENT -> runDependent(task);
            }
            executionService.updateTaskExecutionHistoryToFinish(taskExecutionHistoryObject.id(), "OK");
        } catch (Exception e) {
            executionService.updateTaskExecutionHistoryToFinish(taskExecutionHistoryObject.id(), e);
        }
    }

    private void runSync(TaskEntity task) {
        log.info("SYNC execution: {}", task.getName());
    }

    private void runAsync(TaskEntity task) {
        log.info("ASYNC execution: {}", task.getName());

        taskEventProducer.sendTaskEvent(task.getId());
    }

    private void runSequential(TaskEntity task) {
        log.info("SEQUENTIAL execution: {}", task.getName());
    }

    private void runDependent(TaskEntity task) {
        log.info("DEPENDENT execution: {}", task.getName());
    }

}
