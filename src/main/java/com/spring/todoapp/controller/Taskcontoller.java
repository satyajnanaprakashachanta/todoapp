package com.spring.todoapp.controller;

import com.spring.todoapp.model.Task;
import com.spring.todoapp.service.Taskservice;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@Controller
public class Taskcontoller {
    //creating object for service layer inside our controller layer.
     private Taskservice taskservice;
     public Taskcontoller(Taskservice taskservice){
         this.taskservice=taskservice;
     }
    //getting all task as list
    //why i use model? it is a libry that use to send values from service layer object to web page to add or view
    @GetMapping
    public String gettask(Model model){
        List<Task> tasks =taskservice.getAllTasks();
        //what every we have in service object that was sent to "task" web page with name of task
        model.addAttribute("tasks",tasks);
        //web page name where this gona print of all tasks
        return "task";
    }

    @PostMapping
    public String createtask(@RequestParam String title){
        taskservice.createtask(title);
        /* web page name where this gona print of all tasks */
        return "redirect:/";
    }
    @GetMapping("/complete/{id}")
    public String completeTask(@PathVariable long id) {
        taskservice.markCompleted(id);
        return "redirect:/";
    }

    @PostMapping("/delete/{id}")
    public String delettask(@PathVariable long id) {
        taskservice.deletetask(id);
        return "redirect:/";
    }




}
