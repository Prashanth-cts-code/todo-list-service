package com.todo.todolist.service;

import org.springframework.data.domain.Page;

import com.todo.todolist.dto.TaskRequest;
import com.todo.todolist.dto.TaskResponse;
import com.todo.todolist.enums.TaskStatus;

public interface TaskService {

    TaskResponse createTask(TaskRequest request);

    Page<TaskResponse> getAllTasks(TaskStatus status, int page, int size, String sortBy);

    TaskResponse getTaskByName(String taskName);

    TaskResponse updateTaskStatus(String taskName);
}