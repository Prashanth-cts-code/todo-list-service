package com.todo.todolist.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.todo.todolist.dto.TaskRequest;
import com.todo.todolist.dto.TaskResponse;
import com.todo.todolist.enums.TaskStatus;
import com.todo.todolist.service.TaskService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/todolist/api/v1/user")
@Tag(name = "Todo")
public class TaskController {

    private final TaskService service;

    @PostMapping("/add-list")
    @Operation(summary = "Create Task")
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.createTask(request));
    }

    @GetMapping("/list/all")
    @Operation(summary = "Get All Tasks")
    public ResponseEntity<Page<TaskResponse>> getAllTasks(
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "totalEffortRequired") String sortBy) {

        return ResponseEntity.ok(
                service.getAllTasks(status, page, size, sortBy));
    }

    @GetMapping("/list/{taskName}")
    @Operation(summary = "Get Task By Name")
    public ResponseEntity<TaskResponse> getTask(@PathVariable String taskName) {
        return ResponseEntity.ok(
                service.getTaskByName(taskName));
    }

    @PutMapping("/update/{taskName}")
    @Operation(summary = "Update Task Status")
    public ResponseEntity<TaskResponse> updateStatus(@PathVariable String taskName) {
        return ResponseEntity.ok(
                service.updateTaskStatus(taskName));
    }
}