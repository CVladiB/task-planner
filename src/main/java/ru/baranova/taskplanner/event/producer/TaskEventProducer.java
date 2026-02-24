package ru.baranova.taskplanner.event.producer;

import java.util.UUID;

public interface TaskEventProducer {

    void sendTaskEvent(UUID taskId);

}
