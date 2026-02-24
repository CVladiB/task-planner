package ru.baranova.taskplanner.exception;

public class InvalidCronExpressionException extends RuntimeException {

    public InvalidCronExpressionException() {
        super("""
                Дополнительные данные правила выполнения задачи в формате JSON должны содержать параметр 
                cronExpression. Он отсутствует или невалиден
                """);
    }

}
