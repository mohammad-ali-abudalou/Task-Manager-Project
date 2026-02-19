package com.mohamad.task_manager.repositories;

import com.mohamad.task_manager.dto.TaskDTO;
import com.mohamad.task_manager.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    // The correct way to search for a task by title
    Optional<Task> findByTitle(String title);
    List<Task> findByDeletedTrue();
    List<Task> findByDeletedFalse(); // سنستخدمها لعرض المهام النشطة فقط

}