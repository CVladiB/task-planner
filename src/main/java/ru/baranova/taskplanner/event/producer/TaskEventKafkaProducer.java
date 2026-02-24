package ru.baranova.taskplanner.event.producer;

import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Profile("kafka")
@RequiredArgsConstructor
public class TaskEventKafkaProducer implements TaskEventProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    @Setter
    @Value("${task-planner.event.general-topic}")
    private String topic;

    @Override
    public void sendTaskEvent(UUID taskId) {
        kafkaTemplate.send(topic, taskId.toString());
    }

}
