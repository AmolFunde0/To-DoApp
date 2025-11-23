package com.amol.todo.ToDoApp.repository;

import com.amol.todo.ToDoApp.model.Status;
import com.amol.todo.ToDoApp.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/*public interface TaskRepository extends JpaRepository<Task,Long> {
    List<Task> findByStatus(String status);
    List<Task>findByTitleContainingIgnoreCase(String keyword);
}*/
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus(Status status);
    List<Task> findByTitleContainingIgnoreCase(String keyword);
}
