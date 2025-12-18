package com.stajprojesi.is_takip_sistemi.dto;

import com.stajprojesi.is_takip_sistemi.enums.TaskPriority;
import com.stajprojesi.is_takip_sistemi.enums.TaskStatus;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class TaskUpdateRequest {
    private String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private Long assigneeId; // Görevi kime atayacağız?
    private LocalDateTime dueDate;
}