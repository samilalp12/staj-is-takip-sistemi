package com.stajprojesi.is_takip_sistemi.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "task_comments")
@AttributeOverride(name = "id", column = @Column(name = "comment_id"))
public class TaskComment extends BaseEntity {

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "task_id", nullable = false)
	@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
	private Task task;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "employee_id")
	@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
	private Employee employee; // Yorumu yazan kişi

	@Column(columnDefinition = "TEXT", nullable = false)
	private String content;
}