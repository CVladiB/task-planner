package ru.baranova.taskplanner.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ru.baranova.taskplanner.domain.TaskEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, UUID> {

    List<TaskEntity> findAllByOwnerId(UUID ownerId);

    List<TaskEntity> findAllByName(String name);

    @EntityGraph(attributePaths = {"executionRuleList"})
    @Query("SELECT te FROM TaskEntity te WHERE te.id=:id ")
    Optional<TaskEntity> findByIdWithExecutionRuleList(UUID id);

    @EntityGraph(attributePaths = {"executionRuleList", "executionHistoryList"})
    @Query("SELECT te FROM TaskEntity te WHERE te.id=:id ")
    Optional<TaskEntity> findByIdWithExecutionRuleAndExecutionHistoryList(UUID id);

}
