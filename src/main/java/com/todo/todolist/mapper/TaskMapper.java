package com.todo.todolist.mapper;

import org.springframework.stereotype.Component;

import com.todo.todolist.dto.TaskRequest;
import com.todo.todolist.dto.TaskResponse;
import com.todo.todolist.entity.Task;

@Component
public class TaskMapper {

    public Task toEntity(TaskRequest request) {

        return Task.builder()
                .taskName(request.getTaskName())
                .description(request.getDescription())
                .taskStartDate(request.getTaskStartDate())
                .taskEndDate(request.getTaskEndDate())
                .status(request.getStatus())
                .totalEffortRequired(request.getTotalEffortRequired())
                .build();
    }

    public TaskResponse toResponse(Task task) {

        return TaskResponse.builder()
                .id(task.getId())
                .taskName(task.getTaskName())
                .description(task.getDescription())
                .taskStartDate(task.getTaskStartDate())
                .taskEndDate(task.getTaskEndDate())
                .status(task.getStatus().name())
                .totalEffortRequired(task.getTotalEffortRequired())
                .build();
    }
}