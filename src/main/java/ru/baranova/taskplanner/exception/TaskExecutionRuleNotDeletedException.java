package ru.baranova.taskplanner.exception;

public class TaskExecutionRuleNotDeletedException extends RuntimeException {

    public TaskExecutionRuleNotDeletedException(String message) {
        super(message);
    }

}
