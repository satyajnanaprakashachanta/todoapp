package com.spring.todoapp.repository;

import com.spring.todoapp.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Taskrepository extends JpaRepository<Task, Long> {
}
