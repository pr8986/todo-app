package com.Todo_App.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.Todo_App.Exception.InvalidStatusException;
import com.Todo_App.Exception.ResourceNotFoundException;
import com.Todo_App.entity.TaskStatus;
import com.Todo_App.entity.Todo;
import com.Todo_App.repository.TodoRepository;

@Service
public class TodoServiceImpl {

    @Autowired
    public TodoRepository todoRepository;

    public Todo addTask(Todo task){
        return todoRepository.save(task);
    }

    public List<Todo> getAllTask(){
        return todoRepository.findAll();
    }

    public Todo markCompleted(Long id){
        Todo task=todoRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Todo not found"));
        task.setStatus(TaskStatus.COMPLETED);

        return todoRepository.save(task);
    }

    public Todo updateTitle(Long id, String newTitle){
        Todo task=todoRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Task Not found for title update"));
        task.setTitle(newTitle);
        return todoRepository.save(task);
    }

    public void deleteTask(Long id){
        if(!todoRepository.existsById(id)){
            throw new ResourceNotFoundException("Task not found with id "+ id);
        }
        todoRepository.deleteById(id);
    }

    public TaskStatus getTaskStatus(Long id){
        Todo todo=todoRepository.findById(id).orElseThrow(()->new RuntimeException("Task not found"));

        return todo.getStatus();
    }

    public Todo updateStatus(Long id,String status){
        Todo task=todoRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Task Not Found"));

        try {
            task.setStatus(TaskStatus.valueOf(status.toUpperCase()));
        } catch ( IllegalArgumentException ex) {
            // TODO: handle exception
            throw new InvalidStatusException("Invalid Status : "+ status);
        }
        

        return todoRepository.save(task);
    }

    public Page<Todo> getTasks(Pageable pageable){
        return todoRepository.findAll(pageable);
    }

    public Page<Todo> getTasksByStatus(String status, Pageable pageable){
        TaskStatus taskStatus;
        try {
            taskStatus=TaskStatus.valueOf(status.toUpperCase());
            
        } catch (IllegalArgumentException ex) {
            // TODO: handle exception
            throw new InvalidStatusException("Invalid Status: "+ status);
        }

        return todoRepository.findByStatus(taskStatus,pageable);
    }
}
