package ru.baranova.taskplanner.event.consumer;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Component;
import ru.baranova.taskplanner.service.TaskExecutionService;
import ru.baranova.taskplanner.service.TaskService;

import java.util.UUID;

@Component
@EnableAsync
@RequiredArgsConstructor
public class TaskRunnerKafkaListener {

    private final TaskExecutionService taskExecutionService;
    private final TaskService taskService;

    @Async
    @RetryableTopic
    @KafkaListener(topics = "${task-planner.event.general-topic}")
    public void handleTaskEvent(String taskIdString) {
        UUID taskId = UUID.fromString(taskIdString);
        taskExecutionService.executeTask(taskService.getTaskEntity(taskId));
    }

}
