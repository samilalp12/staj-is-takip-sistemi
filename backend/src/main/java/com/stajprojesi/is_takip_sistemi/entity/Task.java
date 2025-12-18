package com.stajprojesi.is_takip_sistemi.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.stajprojesi.is_takip_sistemi.enums.TaskPriority;
import com.stajprojesi.is_takip_sistemi.enums.TaskStatus;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "tasks")
@AttributeOverride(name = "id", column = @Column(name = "task_id"))
public class Task extends BaseEntity {

	@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "project_id", nullable = false)
	private Project project;

	@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "assignee_id")
	private Employee assignee;

	@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "reporter_id", nullable = false)
	private Employee reporter; // Görevi oluşturan/veren kişi

	@Column(nullable = false)
	private String title;

	@Column(columnDefinition = "TEXT")
	private String description;

	@Enumerated(EnumType.STRING)
	@Column(columnDefinition = "VARCHAR(20) DEFAULT 'TODO'")
	private TaskStatus status;

	@Enumerated(EnumType.STRING)
	@Column(columnDefinition = "VARCHAR(20) DEFAULT 'MEDIUM'")
	private TaskPriority priority;

	@Column(name = "due_date")
	private LocalDateTime dueDate;
}