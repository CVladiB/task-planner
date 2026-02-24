package ru.baranova.taskplanner.exception;

public class TypeOfConditionExecutionIncorrectNumberCronException
        extends TypeOfConditionExecutionIncorrectNumberException {

    public TypeOfConditionExecutionIncorrectNumberCronException() {
        super("Правило выполнения задачи с типом CRON может быть только одно");
    }

}
