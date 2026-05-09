package com.Todo_App.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Todo_App.entity.TaskStatus;
import com.Todo_App.entity.Todo;
import com.Todo_App.service.impl.TodoServiceImpl;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/todos")
public class TodoController {

    @Autowired
    private TodoServiceImpl todoServiceImpl;

    @PostMapping("/task")
    public Todo addTask(@RequestBody @Valid Todo task){
        return todoServiceImpl.addTask(task);
    }

    @GetMapping
    public Page<Todo> getTasks(Pageable pageable,@RequestParam(required = false) String status){
        if(status != null){
            return todoServiceImpl.getTasksByStatus(status,pageable);
        }

        return todoServiceImpl.getTasks(pageable);
    }

    @PutMapping("/{id}/complete")
    public Todo markCompletd(@PathVariable Long id){
        return todoServiceImpl.markCompleted(id);
    }

    @PutMapping("/{id}/title")
    public ResponseEntity<Todo> updateTitle(
        @PathVariable Long id, 
        @RequestBody Map<String,String> body){
        
        String newTitle=body.get("title");

        Todo updateTodo=todoServiceImpl.updateTitle(id, newTitle);
        return ResponseEntity.ok(updateTodo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id){
        todoServiceImpl.deleteTask(id);

        return ResponseEntity.ok("Deleted Successfully");
    }

    @GetMapping("/{id}/taskstatus")
    public TaskStatus getTaskStatus(@PathVariable Long id){
        return todoServiceImpl.getTaskStatus(id);
    }

    @PutMapping("/{id}/status")
    public Todo updateStatus(@PathVariable Long id,@RequestParam String status){
        return todoServiceImpl.updateStatus(id,status);
    }
}
