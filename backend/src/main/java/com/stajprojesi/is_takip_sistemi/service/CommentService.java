package com.stajprojesi.is_takip_sistemi.service;

import com.stajprojesi.is_takip_sistemi.dto.CommentRequest;
import com.stajprojesi.is_takip_sistemi.entity.Employee;
import com.stajprojesi.is_takip_sistemi.entity.Task;
import com.stajprojesi.is_takip_sistemi.entity.TaskComment;
import com.stajprojesi.is_takip_sistemi.repository.EmployeeRepository;
import com.stajprojesi.is_takip_sistemi.repository.TaskCommentRepository;
import com.stajprojesi.is_takip_sistemi.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final TaskCommentRepository commentRepository;
    private final TaskRepository taskRepository;
    private final EmployeeRepository employeeRepository;

    // Yorum Ekle
    public TaskComment addComment(CommentRequest request, String userEmail) {
        // 1. Görevi bul
        Task task = taskRepository.findById(request.getTaskId())
                .orElseThrow(() -> new RuntimeException("Görev bulunamadı!"));

        // 2. Yorumu yazan çalışanı bul
        Employee author = employeeRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı!"));

        // 3. Yorumu oluştur
        TaskComment comment = new TaskComment();
        comment.setTask(task);
        comment.setEmployee(author);
        comment.setContent(request.getContent());

        return commentRepository.save(comment);
    }

    // Göreve ait yorumları getir
    public List<TaskComment> getCommentsByTask(Long taskId) {
        return commentRepository.findByTaskIdOrderByCreatedAtAsc(taskId);
    }
}