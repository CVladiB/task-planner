package ru.baranova.taskplanner.exception;

public class TaskNotFoundException extends RuntimeException {

    public TaskNotFoundException() {
        super("Задача с заданными параметрами не найдена");
    }

}
