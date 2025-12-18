package com.stajprojesi.is_takip_sistemi.dto;

import com.stajprojesi.is_takip_sistemi.enums.TaskPriority;
import com.stajprojesi.is_takip_sistemi.enums.TaskStatus;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class TaskRequest {
    private Long projectId; // Görev hangi projeye ait?
    private Long assigneeId; // Kime atandı? (Boş olabilir)
    private String title;
    private String description;
    private TaskStatus status; // TODO, IN_PROGRESS...
    private TaskPriority priority; // LOW, HIGH...
    private LocalDateTime dueDate; // Bitiş tarihi
}