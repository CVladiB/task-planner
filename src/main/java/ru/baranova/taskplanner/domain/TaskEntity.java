package ru.baranova.taskplanner.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.baranova.taskplanner.domain.listener.TaskListener;
import ru.baranova.taskplanner.model.ExecutionStrategy;
import ru.baranova.taskplanner.model.TaskStatus;
import ru.baranova.taskplanner.model.TaskType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "task", schema = "scheduler")
@EntityListeners(TaskListener.class)
public class TaskEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "owner_id", nullable = false, updatable = false)
    private UUID ownerId;

    @Enumerated(EnumType.STRING)
    @Column(name = "execution_strategy", nullable = false)
    private ExecutionStrategy executionStrategy;

    @Enumerated(EnumType.STRING)
    @Column(name = "task_type", nullable = false)
    private TaskType taskType;

    @Enumerated(EnumType.STRING)
    @Column(name = "task_status", nullable = false)
    private TaskStatus taskStatus;

    @Column(name = "payload")
    private String payload;

    @OneToMany(mappedBy = "task", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TaskExecutionRuleEntity> executionRuleList = new ArrayList<>();

    @Column(name = "created_date_time", nullable = false, updatable = false)
    private LocalDateTime createdLocalDateTime;

    @Column(name = "updated_date_time")
    private LocalDateTime updatedLocalDateTime;

    @OneToMany(mappedBy = "task", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TaskExecutionHistoryEntity> executionHistoryList = new ArrayList<>();

}