package ru.baranova.taskplanner.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.baranova.taskplanner.model.TypeOfConditionExecution;

import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "task_execution_rule", schema = "scheduler")
public class TaskExecutionRuleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_of_condition_execution", nullable = false)
    private TypeOfConditionExecution typeOfConditionExecution;

    @Column(name = "schedule_data")
    private String scheduleData;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id", nullable = false, updatable = false)
    private TaskEntity task;

    @Column(name = "is_status_active")
    private boolean isStatusActive = true;

}
