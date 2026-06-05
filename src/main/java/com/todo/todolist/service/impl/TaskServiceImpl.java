package com.todo.todolist.service.impl;

import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.todo.todolist.dto.TaskRequest;
import com.todo.todolist.dto.TaskResponse;
import com.todo.todolist.entity.Task;
import com.todo.todolist.enums.TaskStatus;
import com.todo.todolist.exception.BadRequestException;
import com.todo.todolist.exception.ResourceNotFoundException;
import com.todo.todolist.mapper.TaskMapper;
import com.todo.todolist.repository.TaskRepository;
import com.todo.todolist.service.TaskService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repository;
    private final TaskMapper mapper;

    @Override
    public TaskResponse createTask(TaskRequest request) {

        log.info("Creating task {}", request.getTaskName());

        if (request.getTaskEndDate().isBefore(request.getTaskStartDate())) {
            throw new BadRequestException(
                    "Task End Date " + request.getTaskEndDate()
                            + " should be greater than Task Start Date "
                            + request.getTaskStartDate());
        }

        Task task = mapper.toEntity(request);

        return mapper.toResponse(repository.save(task));
    }

    @Override
    public Page<TaskResponse> getAllTasks(
            TaskStatus status,
            int page,
            int size,
            String sortBy) {

        log.info(
                "Fetching tasks - status: {}, page: {}, size: {}, sortBy: {}",
                status,
                page,
                size,
                sortBy);

        Pageable pageable =
                PageRequest.of(page, size,
                        Sort.by(sortBy).descending());

        Page<Task> tasks;

        if (status != null) {
            tasks = repository.findByStatus(status, pageable);
        } else {
            tasks = repository.findAll(pageable);
        }

        return tasks.map(mapper::toResponse);
    }

    @Override
    public TaskResponse getTaskByName(String taskName) {

        log.info("Fetching task by name: {}", taskName);

        Task task = repository.findByTaskName(taskName)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found: " + taskName));

        return mapper.toResponse(task);
    }

    @Override
    public TaskResponse updateTaskStatus(String taskName) {

        log.info("Updating status for task: {}", taskName);

        Task task = repository.findByTaskName(taskName)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found: " + taskName));

        if (task.getTaskEndDate().isBefore(LocalDate.now())) {
            task.setStatus(TaskStatus.PENDING);
        } else {
            task.setStatus(TaskStatus.COMPLETED);
        }

        Task updatedTask = repository.save(task);

        return mapper.toResponse(updatedTask);
    }
}