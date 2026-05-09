package com.Todo_App.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.Todo_App.entity.TaskStatus;
import com.Todo_App.entity.Todo;

public interface TodoService {
    Todo addTask(Todo task);
    List<Todo> getAllTask();
    Todo markCompleted(Long id);
    Todo updateTitle(Long id, String newTitle);
    void deleteTask(Long id);
    TaskStatus getTaskStatus(Long id);
    Todo updateStatus(Long id,String status);
    Page<Todo> getTasks(Pageable pageable);
    Page<Todo> getTasksByStatus(String status, Pageable pageable);

}
