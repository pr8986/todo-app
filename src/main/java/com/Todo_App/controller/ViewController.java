package com.Todo_App.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.Todo_App.Exception.InvalidStatusException;
import com.Todo_App.entity.TaskStatus;
import com.Todo_App.entity.Todo;
import com.Todo_App.service.impl.TodoServiceImpl;

@Controller
public class ViewController {

    @Autowired
    private TodoServiceImpl todoServiceImpl;

    @GetMapping("/")
    public String home(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "4") int size,
        @RequestParam(defaultValue = "ALL") String filter, 
        @RequestParam(required = false) Long editId ,Model model){
        
        Pageable pageable = PageRequest.of(page, size);

        Page<Todo> todoPage;

        if(filter.equalsIgnoreCase("ALL")){
            todoPage = todoServiceImpl.getTasks(pageable);
        }
        else{
            todoPage = todoServiceImpl.getTasksByStatus(filter, pageable);
        }

        model.addAttribute("todos", todoPage.getContent());

        model.addAttribute("todoPage", todoPage);

        model.addAttribute("currentPage", page);

        model.addAttribute("filter", filter);

        //Empty object for form binding
        model.addAttribute("todo", new Todo());

        // Send enum value to HTML Page
        model.addAttribute("statuses", TaskStatus.values());

        //Send editId
        model.addAttribute("editId", editId);
        return "index";
    }

    @PostMapping("/add")
    public String addTask(@ModelAttribute Todo todo){
        todoServiceImpl.addTask(todo);

        //Redirect to HomePage
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id){
        todoServiceImpl.deleteTask(id);
        return "redirect:/";
    }

    @PostMapping("/update-status/{id}")
    public String updateStatus(@PathVariable Long id, @RequestParam String status){
        todoServiceImpl.updateStatus(id, status);
        return "redirect:/";
    }

    @PostMapping("/update-title/{id}")
    public String updateTitle(@PathVariable Long id, @RequestParam String title){
        todoServiceImpl.updateTitle(id,title);
        return "redirect:/";
    }

    
}
