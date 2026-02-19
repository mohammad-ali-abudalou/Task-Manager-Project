package com.mohamad.task_manager.controllers;

import com.mohamad.task_manager.dto.TaskDTO;
import com.mohamad.task_manager.models.Task;
import com.mohamad.task_manager.services.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks") // معيار احترافي للـ Versioning
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000") // تمهيداً لربط React لاحقاً
public class TaskController {

    private final TaskService taskService;

    @GetMapping
    public List<TaskDTO> getAllTasks() {
        return taskService.getAllTasks();
    }

    @PostMapping
    public TaskDTO createTask(@Valid @RequestBody Task task) {
        return taskService.createTask(task);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteById(id);
        return ResponseEntity.ok().build();
        //return ResponseEntity.noContent().build(); // We revert to 204 No Content after deletion.
    }

    @GetMapping("/deleted")
    public List<TaskDTO> getDeletedTasks() {
        return taskService.getDeletedTasks();
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskDTO> updateTask(@PathVariable Long id, @RequestBody Task taskDetails) {
        TaskDTO updatedTask = taskService.updateTask(id, taskDetails);
        return ResponseEntity.ok(updatedTask);
    }
}