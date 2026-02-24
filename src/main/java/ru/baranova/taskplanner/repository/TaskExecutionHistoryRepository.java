package ru.baranova.taskplanner.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.baranova.taskplanner.domain.TaskExecutionHistoryEntity;

import java.util.UUID;

@Repository
public interface TaskExecutionHistoryRepository extends JpaRepository<TaskExecutionHistoryEntity, UUID> {

    Page<TaskExecutionHistoryEntity> findAllByTaskId(UUID taskId, Pageable pageable);

}
