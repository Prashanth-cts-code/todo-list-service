package com.todo.todolist.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.todo.todolist.entity.Task;
import com.todo.todolist.enums.TaskStatus;

public interface TaskRepository extends JpaRepository<Task, Long> {

    Optional<Task> findByTaskName(String taskName);

    Page<Task> findByStatus(TaskStatus status, Pageable pageable);
}