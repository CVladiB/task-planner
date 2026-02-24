package ru.baranova.taskplanner.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;
import ru.baranova.taskplanner.domain.TaskEntity;
import ru.baranova.taskplanner.domain.TaskExecutionRuleEntity;
import ru.baranova.taskplanner.dto.TaskCreateRequest;
import ru.baranova.taskplanner.dto.TaskExecutionRuleCreateRequest;
import ru.baranova.taskplanner.dto.TaskResponse;
import ru.baranova.taskplanner.dto.TaskUpdateRequest;
import ru.baranova.taskplanner.exception.TaskNotFoundException;
import ru.baranova.taskplanner.factory.TaskFactory;
import ru.baranova.taskplanner.model.ExecutionStrategy;
import ru.baranova.taskplanner.model.TaskStatus;
import ru.baranova.taskplanner.model.TaskType;
import ru.baranova.taskplanner.repository.TaskRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceImplTest {

    private final UUID taskId = UUID.randomUUID();
    private final UUID ownerId = UUID.randomUUID();
    private TaskCreateRequest createRequest;
    private TaskUpdateRequest updateRequest;
    private TaskResponse taskResponse;
    private TaskEntity taskEntity;
    private TaskExecutionRuleEntity ruleEntity;

    @Mock
    private TaskRepository repository;
    @Mock
    private TaskExecutionRuleService taskExecutionRuleService;
    @Mock
    private ApplicationEventPublisher publisher;
    @InjectMocks
    private TaskServiceImpl taskService;

    @BeforeEach
    void setUp() {
        createRequest = new TaskCreateRequest(
                "Task Name",
                "Task Description",
                ownerId,
                ExecutionStrategy.SYNC,
                TaskType.NOTIFICATION,
                "{}",
                List.of(new TaskExecutionRuleCreateRequest(null, "data"))
        );

        updateRequest = new TaskUpdateRequest(
                taskId,
                "Updated Name",
                "Updated Description",
                ExecutionStrategy.ASYNC,
                TaskType.MESSAGING,
                TaskStatus.ACTIVE,
                "{}",
                List.of()
        );

        taskEntity = new TaskEntity();
        taskEntity.setId(taskId);
        taskEntity.setOwnerId(ownerId);
        taskEntity.setName(createRequest.name());
        taskEntity.setDescription(createRequest.description());
        taskEntity.setExecutionStrategy(createRequest.executionStrategy());
        taskEntity.setTaskType(createRequest.taskType());

        ruleEntity = new TaskExecutionRuleEntity();
        ruleEntity.setId(UUID.randomUUID());
        ruleEntity.setTask(taskEntity);

        taskEntity.setExecutionRuleList(List.of(ruleEntity));

        taskResponse = TaskFactory.toDto(taskEntity);
    }

    // -------------------- createTask --------------------

    @Test
    void givenTaskCreateRequest_whenCreateTask_thenReturnTaskResponse() {
        when(repository.save(any())).thenReturn(taskEntity);

        TaskResponse actual = taskService.createTask(createRequest);

        assertEquals(taskResponse, actual);
    }

    // -------------------- readTask --------------------

    @Test
    void givenTaskId_whenExists_thenReturnTaskResponse() {
        when(repository.findByIdWithExecutionRuleAndExecutionHistoryList(taskId)).thenReturn(Optional.of(taskEntity));

        TaskResponse actual = taskService.readTask(taskId);

        assertEquals(taskResponse, actual);
    }

    @Test
    void givenTaskIdToReadTask_whenNotExists_thenThrow() {
        when(repository.findByIdWithExecutionRuleAndExecutionHistoryList(taskId)).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class, () -> taskService.readTask(taskId));
    }

    // -------------------- readAllTasksByOwnerId --------------------

    @Test
    void givenOwnerId_whenTasksExist_thenReturnListOfTaskResponse() {
        when(repository.findAllByOwnerId(ownerId)).thenReturn(List.of(taskEntity));

        List<TaskResponse> actual = taskService.readAllTasksByOwnerId(ownerId);

        assertEquals(List.of(taskResponse), actual);
    }

    @Test
    void givenOwnerIdToRead_whenNoTasks_thenThrow() {
        when(repository.findAllByOwnerId(ownerId)).thenReturn(List.of());

        assertThrows(TaskNotFoundException.class, () -> taskService.readAllTasksByOwnerId(ownerId));
    }

    // -------------------- readTaskByName --------------------

    @Test
    void givenTaskName_whenTasksExist_thenReturnListOfTaskResponse() {
        when(repository.findAllByName("Task Name")).thenReturn(List.of(taskEntity));

        List<TaskResponse> actual = taskService.readTaskByName("Task Name");

        assertEquals(List.of(taskResponse), actual);
    }

    @Test
    void givenTaskName_whenNoTasks_thenThrow() {
        when(repository.findAllByName("Task Name")).thenReturn(List.of());

        assertThrows(TaskNotFoundException.class, () -> taskService.readTaskByName("Task Name"));
    }

    // -------------------- updateTask --------------------

    @Test
    void givenTaskUpdateRequest_whenUpdateTask_thenReturnTaskResponse() {
        when(repository.findByIdWithExecutionRuleList(taskId)).thenReturn(Optional.of(taskEntity));
        when(repository.save(any())).thenReturn(taskEntity);

        TaskResponse actual = taskService.updateTask(updateRequest);

        TaskResponse expected = TaskFactory.toDto(taskEntity);

        assertEquals(expected, actual);
    }

    // -------------------- updateTaskStatus --------------------

    @Test
    void givenTaskIdAndStatus_whenUpdateToActive_thenEnableExecutionRules() {
        when(repository.findByIdWithExecutionRuleList(taskId)).thenReturn(Optional.of(taskEntity));
        when(repository.save(any())).thenReturn(taskEntity);

        TaskResponse actual = taskService.updateTaskStatus(taskId, TaskStatus.ACTIVE);

        verify(taskExecutionRuleService, times(1)).updateTaskExecutionRuleStatusActive(any(), eq(true));
        assertEquals(taskResponse.id(), actual.id());
    }

    @Test
    void givenTaskIdAndStatus_whenUpdateToPaused_thenDisableExecutionRules() {
        when(repository.findByIdWithExecutionRuleList(taskId)).thenReturn(Optional.of(taskEntity));
        when(repository.save(any())).thenReturn(taskEntity);

        TaskResponse actual = taskService.updateTaskStatus(taskId, TaskStatus.PAUSED);

        verify(taskExecutionRuleService, times(1)).updateTaskExecutionRuleStatusActive(any(), eq(false));
        assertEquals(taskResponse.id(), actual.id());
    }

    @Test
    void givenTaskIdAndStatus_whenUpdateToDisabled_thenDisableExecutionRules() {
        when(repository.findByIdWithExecutionRuleList(taskId)).thenReturn(Optional.of(taskEntity));
        when(repository.save(any())).thenReturn(taskEntity);

        TaskResponse actual = taskService.updateTaskStatus(taskId, TaskStatus.DISABLED);

        verify(taskExecutionRuleService, times(1)).updateTaskExecutionRuleStatusActive(any(), eq(false));
        assertEquals(taskResponse.id(), actual.id());
    }

    // -------------------- deleteTask --------------------

    @Test
    void givenTaskId_whenExists_thenDeleteTask() {
        when(repository.findById(taskId)).thenReturn(Optional.of(taskEntity));

        taskService.deleteTask(taskId);

        verify(repository).delete(taskEntity);
    }

    @Test
    void givenTaskIdToDelete_whenNotExists_thenThrow() {
        when(repository.findById(taskId)).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class, () -> taskService.deleteTask(taskId));
    }

    // -------------------- deleteAllTasksByOwnerId --------------------

    @Test
    void givenOwnerId_whenTasksExist_thenDeleteAll() {
        when(repository.findAllByOwnerId(ownerId)).thenReturn(List.of(taskEntity));

        taskService.deleteAllTasksByOwnerId(ownerId);

        verify(repository).deleteAll(List.of(taskEntity));
    }

    @Test
    void givenOwnerIdToDelete_whenNoTasks_thenThrow() {
        when(repository.findAllByOwnerId(ownerId)).thenReturn(List.of());

        assertThrows(TaskNotFoundException.class, () -> taskService.deleteAllTasksByOwnerId(ownerId));
    }
}