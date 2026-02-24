package ru.baranova.taskplanner.event.producer;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import ru.baranova.taskplanner.event.dto.TaskEventDto;

import java.util.UUID;

@Component

@Profile("application")
@RequiredArgsConstructor
public class TaskEventApplicationEventProducer implements TaskEventProducer {

    private final ApplicationEventPublisher publisher;

    @Override
    public void sendTaskEvent(UUID taskId) {
        publisher.publishEvent(new TaskEventDto(taskId));
    }

}
