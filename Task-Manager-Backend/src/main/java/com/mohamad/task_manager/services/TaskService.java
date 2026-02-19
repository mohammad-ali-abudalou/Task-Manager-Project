package com.mohamad.task_manager.services;

import com.mohamad.task_manager.dto.TaskDTO;
import com.mohamad.task_manager.models.Task;
import com.mohamad.task_manager.repositories.TaskRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
import jakarta.persistence.EntityNotFoundException;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<TaskDTO> getAllTasks() {
        return repository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public TaskDTO createTask(Task task) {
        return convertToDTO(repository.save(task));
    }

    public void deleteByTitle(String title) {
        Task task = repository.findByTitle(title)
                .orElseThrow(() -> new EntityNotFoundException("The task does not exist!"));
        repository.delete(task);
    }

    public void deleteById(Long id) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Task not found"));
        task.setDeleted(true); // Delete it.
        repository.save(task); // Save the edit.
    }

    // Magical Conversion Method.
    private TaskDTO convertToDTO(Task task) {
        TaskDTO dto = new TaskDTO();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setDeleted(task.isDeleted());
        dto.setStatus(task.getStatus());
        dto.setCreatedAt(task.getCreatedAt());
        return dto;
    }

    public List<TaskDTO> getDeletedTasks() {
        return repository.findByDeletedTrue().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public TaskDTO updateTask(Long id, Task taskDetails) {
        // Search for the task in the database.
        Task existingTask = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Task not found with id: " + id));

        // Update the fields with the new values coming from the Frontend.
        existingTask.setTitle(taskDetails.getTitle());
        existingTask.setDescription(taskDetails.getDescription());
        existingTask.setStatus(taskDetails.getStatus());
        existingTask.setDeleted(taskDetails.isDeleted());

        // Save changes and restore the updated object.
        return convertToDTO(repository.save(existingTask));
    }
}