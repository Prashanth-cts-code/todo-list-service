package com.todo.todolist.dto;

import java.time.LocalDate;

import com.todo.todolist.enums.TaskStatus;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TaskRequest {

    @NotBlank(message = "Task Name is mandatory")
    private String taskName;

    @NotBlank(message = "Description is mandatory")
    private String description;

    @NotNull(message = "Task Start Date is mandatory")
    private LocalDate taskStartDate;

    @NotNull(message = "Task End Date is mandatory")
    private LocalDate taskEndDate;

    @NotNull(message = "Status is mandatory")
    private TaskStatus status;

    @NotNull(message = "Total Effort Required is mandatory")
    @Min(value = 1, message = "Total Effort Required should be greater than 0")
    private Integer totalEffortRequired;
}