package ru.baranova.taskplanner.exception;

public class TaskExecutionRuleTheOnlyOneException extends TaskExecutionRuleNotDeletedException {

    public TaskExecutionRuleTheOnlyOneException() {
        super("Правило выполнения задачи невозможно удалить, т.к. должно быть не менее одного правила на задачу");
    }

}
