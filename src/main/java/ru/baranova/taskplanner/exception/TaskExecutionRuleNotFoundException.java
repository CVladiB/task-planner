package ru.baranova.taskplanner.exception;

public class TaskExecutionRuleNotFoundException extends RuntimeException {

    public TaskExecutionRuleNotFoundException() {
        super("Правило выполнения задачи с заданными параметрами не найдено");
    }

}
