package com.Todo_App.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.Todo_App.entity.TaskStatus;
import com.Todo_App.entity.Todo;
import java.util.List;


public interface TodoRepository extends JpaRepository<Todo,Long> {
    Page<Todo> findByStatus(TaskStatus status,Pageable pageable);
}
