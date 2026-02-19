package com.mohamad.task_manager.models;

import com.mohamad.task_manager.models.enums.TaskStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.hibernate.annotations.SoftDelete;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
// This add-on works directly in modern versions and automatically creates a 'deleted' column.
//@SoftDelete
@Data
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "The task title cannot be blank.")
    @Size(min = 3, message = "The title must be at least 3 characters long.")
    private String title;

    @Size(min = 10, message = "The description must be at least 10 characters long.")
    private String description;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @Enumerated(EnumType.STRING)
    private TaskStatus status = TaskStatus.TODO; // Default state.

    @Column(nullable = false)
    private boolean deleted = false; // هذا الحقل الآن فريد ولن يسبب تكراراً
}