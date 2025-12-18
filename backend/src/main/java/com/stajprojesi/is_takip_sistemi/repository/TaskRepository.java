package com.stajprojesi.is_takip_sistemi.repository;

import com.stajprojesi.is_takip_sistemi.entity.Task;
import com.stajprojesi.is_takip_sistemi.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

	List<Task> findByProjectId(Long projectId);

	List<Task> findByAssigneeId(Long assigneeId);

	List<Task> findByStatus(TaskStatus status);
}