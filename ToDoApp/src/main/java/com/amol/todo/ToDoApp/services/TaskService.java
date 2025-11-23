package com.amol.todo.ToDoApp.services;

import com.amol.todo.ToDoApp.model.Task;

import java.util.List;

public interface TaskService {
    // Create a new task
    Task CreateTask(Task task);
    // Get all tasks
    List<Task> getAllTasks();
    // Get tasks By ID
    Task getTaskById(Long id);
    // Update Tasks tasks
    Task updateTask(Long id, Task updatedTask);
    //Delete The Tasks
    void deleteTask(Long id);
    //Mark task as complete
    Task markCompleted(Long id);
    //Get Tasks by Status
    List<Task> getTaskByStatus(String upperCase);
    //Search task by the key words
    List<Task> searchTasks(String keyword);
}
