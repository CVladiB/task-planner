package ru.baranova.taskplanner.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.baranova.taskplanner.domain.listener.TaskExecutionHistoryListener;
import ru.baranova.taskplanner.model.ExecutionStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "task_execution_history", schema = "scheduler")
@EntityListeners(TaskExecutionHistoryListener.class)
public class TaskExecutionHistoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id", nullable = false, updatable = false)
    private TaskEntity task;

    @Enumerated(EnumType.STRING)
    @Column(name = "execution_status", nullable = false)
    private ExecutionStatus executionStatus;

    @Column(name = "started_date_time", nullable = false, updatable = false)
    private LocalDateTime startedLocalDateTime;

    @Column(name = "finished_date_time")
    private LocalDateTime finishedLocalDateTime;

    @Column(name = "result")
    private String result;

}
