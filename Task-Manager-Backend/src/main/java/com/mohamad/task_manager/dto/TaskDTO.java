package com.mohamad.task_manager.dto;

import com.mohamad.task_manager.models.enums.TaskStatus;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class TaskDTO {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime createdAt;
    private TaskStatus status;
    private boolean deleted;
}