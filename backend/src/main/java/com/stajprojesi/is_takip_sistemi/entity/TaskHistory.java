package com.stajprojesi.is_takip_sistemi.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "task_history")
@AttributeOverride(name = "id", column = @Column(name = "history_id"))
public class TaskHistory extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id", nullable = false)
    private Task task;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee employee; // Değişikliği yapan

    @Column(name = "field_changed", nullable = false, length = 50)
    private String fieldChanged; // Örn: status, priority, assignee

    @Column(name = "old_value")
    private String oldValue;

    @Column(name = "new_value")
    private String newValue;
}