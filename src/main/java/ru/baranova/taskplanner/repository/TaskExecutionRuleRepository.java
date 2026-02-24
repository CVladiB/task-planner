package ru.baranova.taskplanner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.baranova.taskplanner.domain.TaskExecutionRuleEntity;

import java.util.List;
import java.util.UUID;

@Repository
public interface TaskExecutionRuleRepository extends JpaRepository<TaskExecutionRuleEntity, UUID> {

    List<TaskExecutionRuleEntity> readAllByTaskId(UUID taskId);

    long countByTaskId(UUID taskId);

}
