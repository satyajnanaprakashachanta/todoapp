package com.spring.todoapp.service;

import com.spring.todoapp.model.Task;
import com.spring.todoapp.repository.Taskrepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Taskservice {

    private final Taskrepository taskRepository;

    public Taskservice(Taskrepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
        List<Task> tasks = taskRepository.findAll();
        System.out.println(">>> Loaded tasks count = " + tasks.size());
        return tasks;
    }

    public void createtask(String title) {
        Task task = new Task();
        task.setTitle(title);
        task.setStatus(false);
        taskRepository.save(task);
    }



    public void markCompleted(long id) {
        Task task = taskRepository.findById(id).orElseThrow();
        task.setStatus(true);
        taskRepository.save(task);
    }

    public void deletetask(long id) {
        Task task = taskRepository.findById(id).orElseThrow();
        task.setStatus(true);
        taskRepository.delete(task);
    }
}
