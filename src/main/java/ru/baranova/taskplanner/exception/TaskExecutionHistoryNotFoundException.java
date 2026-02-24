package ru.baranova.taskplanner.exception;

public class TaskExecutionHistoryNotFoundException extends RuntimeException {

    public TaskExecutionHistoryNotFoundException() {
        super("История задачи с заданными параметрами не найдена");
    }

}
