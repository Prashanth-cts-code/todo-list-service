package com.todo.todolist.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum TaskStatus {

    PENDING,
    COMPLETED;

    @JsonCreator
    public static TaskStatus fromValue(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return TaskStatus.valueOf(value.toUpperCase());
    }
}