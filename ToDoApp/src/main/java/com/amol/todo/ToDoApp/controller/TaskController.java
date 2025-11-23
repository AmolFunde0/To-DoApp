package com.amol.todo.ToDoApp.controller;

import com.amol.todo.ToDoApp.model.Task;
import com.amol.todo.ToDoApp.services.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:3001/")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService=taskService;
    }
    //Create a new task
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task){
        Task savedTask = taskService.CreateTask(task);
        return new ResponseEntity<>(savedTask, HttpStatus.CREATED);
    }

    //get All tasks
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(){
        List<Task> tasks = taskService.getAllTasks();
            return ResponseEntity.ok(tasks);

    }

    //get Task By ID
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id){
        Task task=taskService.getTaskById(id);
        return ResponseEntity.ok(task);
    }

    //Update a Task
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id,@RequestBody Task updatedTask){
        Task task =taskService.updateTask(id,updatedTask);
        return ResponseEntity.ok(task);
    }

    //Delete the task by id
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
        return ResponseEntity.ok("Task deleted Successfully...");
    }

    //Mark Task As Completed
    @PutMapping("/{id}/complete")
    public ResponseEntity<Task> markTaskCompleted(@PathVariable Long id){
        Task task =taskService.markCompleted(id);
        return ResponseEntity.ok(task);

    }
    //Get Task By Status: Pending / Completed
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Task>> getTaskByStatus(@PathVariable String status){
        List<Task> tasks = taskService.getTaskByStatus(status.toUpperCase());
        return ResponseEntity.ok(tasks);
    }


    //Search task by the Keyword
    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<Task>> searchTasks(@PathVariable String keyword){
        List<Task>tasks=taskService.searchTasks(keyword);
        return ResponseEntity.ok(tasks);
    }



}
