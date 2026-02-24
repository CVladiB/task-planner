-- Схема Планировщик задач и запусков
CREATE SCHEMA IF NOT EXISTS scheduler;
COMMENT ON SCHEMA scheduler IS 'Планировщик задач и запусков';

-- Таблица Задача
CREATE TABLE scheduler.task
(
    id                 UUID PRIMARY KEY      DEFAULT gen_random_uuid(),
    name               VARCHAR(255) NOT NULL,
    description        VARCHAR(4000),
    owner_id           UUID         NOT NULL,
    execution_strategy VARCHAR(50)  NOT NULL,
    task_type          VARCHAR(50)  NOT NULL,
    task_status        VARCHAR(50)  NOT NULL,
    payload            VARCHAR(4000),
    created_date_time  TIMESTAMP    NOT NULL DEFAULT now(),
    updated_date_time  TIMESTAMP
);
COMMENT ON TABLE scheduler.task IS 'Задача';
COMMENT ON COLUMN scheduler.task.id IS 'Уникальный идентификатор задачи';
COMMENT ON COLUMN scheduler.task.name IS 'Название задачи';
COMMENT ON COLUMN scheduler.task.description IS 'Описание задачи';
COMMENT ON COLUMN scheduler.task.owner_id IS 'Владелец задачи';
COMMENT ON COLUMN scheduler.task.execution_strategy IS 'Стратегия выполнения задачи';
COMMENT ON COLUMN scheduler.task.task_type IS 'Тип задачи';
COMMENT ON COLUMN scheduler.task.task_status IS 'Статус задачи';
COMMENT ON COLUMN scheduler.task.payload IS 'Дополнительные данные задачи в формате JSON';
COMMENT ON COLUMN scheduler.task.created_date_time IS 'Время создания задачи';
COMMENT ON COLUMN scheduler.task.updated_date_time IS 'Время последнего обновления задачи';

-- Таблица Правила выполнения задачи
CREATE TABLE scheduler.task_execution_rule
(
    id                          UUID PRIMARY KEY     DEFAULT gen_random_uuid(),
    type_of_condition_execution VARCHAR(50) NOT NULL,
    schedule_data               VARCHAR(4000),
    task_id                     UUID REFERENCES scheduler.task (id) ON DELETE CASCADE,
    is_status_active            BOOLEAN     NOT NULL DEFAULT TRUE
);
COMMENT ON TABLE scheduler.task_execution_rule IS 'Правило выполнения задачи';
COMMENT ON COLUMN scheduler.task_execution_rule.id IS 'Уникальный идентификатор правила';
COMMENT ON COLUMN scheduler.task_execution_rule.type_of_condition_execution IS 'Тип условия выполнения задачи';
COMMENT ON COLUMN scheduler.task_execution_rule.schedule_data
    IS 'Дополнительные данные правила выполнения задачи в формате JSON';
COMMENT ON COLUMN scheduler.task_execution_rule.task_id IS 'Ссылка на задачу, к которой относится правило';
COMMENT ON COLUMN scheduler.task_execution_rule.is_status_active IS 'Флаг активности правила';

-- Таблица История выполнения задачи
CREATE TABLE scheduler.task_execution_history
(
    id                 UUID PRIMARY KEY     DEFAULT gen_random_uuid(),
    task_id            UUID REFERENCES scheduler.task (id) ON DELETE CASCADE,
    execution_status   VARCHAR(50) NOT NULL,
    started_date_time  TIMESTAMP   NOT NULL DEFAULT now(),
    finished_date_time TIMESTAMP,
    result             VARCHAR(4000)
);
COMMENT ON TABLE scheduler.task_execution_history IS 'История выполнения задачи';
COMMENT ON COLUMN scheduler.task_execution_history.id IS 'Уникальный идентификатор записи выполнения задачи';
COMMENT ON COLUMN scheduler.task_execution_history.task_id IS 'Ссылка на задачу, которую выполняли';
COMMENT ON COLUMN scheduler.task_execution_history.execution_status IS 'Статус выполнения задачи';
COMMENT ON COLUMN scheduler.task_execution_history.started_date_time IS 'Время начала выполнения';
COMMENT ON COLUMN scheduler.task_execution_history.finished_date_time IS 'Время окончания выполнения';
COMMENT ON COLUMN scheduler.task_execution_history.result IS 'Результат выполнения в формате JSON';
