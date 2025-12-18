package com.stajprojesi.is_takip_sistemi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stajprojesi.is_takip_sistemi.entity.TaskComment;

public interface TaskCommentRepository extends JpaRepository<TaskComment, Long> {
	
	List<TaskComment> findByTaskId(Long taskId);

	// Bir göreve ait yorumları getir (Eskiden yeniye doğru sıralı)
    List<TaskComment> findByTaskIdOrderByCreatedAtAsc(Long taskId);
}
