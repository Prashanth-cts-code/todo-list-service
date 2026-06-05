package com.todo.todolist.dto;

import java.time.LocalDate;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TaskResponse {

    private Long id;
    private String taskName;
    private String description;
    private LocalDate taskStartDate;
    private LocalDate taskEndDate;
    private String status;
    private Integer totalEffortRequired;
}