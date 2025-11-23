package com.amol.todo.ToDoApp.services;

import com.amol.todo.ToDoApp.model.Status;
import com.amol.todo.ToDoApp.model.Task;
import com.amol.todo.ToDoApp.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService{

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository  taskRepository){
        this.taskRepository=taskRepository;
    }

    @Override
    public Task CreateTask(Task task) {
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task Not Found With id : "+ id));
    }

    @Override
    public Task updateTask(Long id, Task updatedTask) {
        Task existingTask = getTaskById(id);
        existingTask.setTitle(updatedTask.getTitle());
        existingTask.setDescription(updatedTask.getDescription());
        existingTask.setPriority(updatedTask.getPriority());
        existingTask.setDueDate(updatedTask.getDueDate());
        existingTask.setReminderTime(updatedTask.getReminderTime());
        existingTask.setStatus(updatedTask.getStatus());

        return taskRepository.save(existingTask);
    }

    @Override
    public void deleteTask(Long id) {
        Task task =getTaskById(id);
        taskRepository.delete(task);

    }

    @Override
    public Task markCompleted(Long id) {
        Task task =getTaskById(id);
        task.setStatus(Status.COMPLETED);
        return taskRepository.save(task);
    }

   /* @Override
    public List<Task> getTaskByStatus(String status) {
        return taskRepository.findByStatus(status);
    }*/
   @Override
   public List<Task> getTaskByStatus(String status) {
       Status enumStatus = Status.valueOf(status.toUpperCase());
       return taskRepository.findByStatus(enumStatus);
   }

    @Override
    public List<Task> searchTasks(String keyword) {
        return taskRepository.findByTitleContainingIgnoreCase(keyword);
    }
}
