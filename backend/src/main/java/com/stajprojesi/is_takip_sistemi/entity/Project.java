package com.stajprojesi.is_takip_sistemi.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.stajprojesi.is_takip_sistemi.enums.ProjectStatus;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "projects")
@AttributeOverride(name = "id", column = @Column(name = "project_id"))
public class Project extends BaseEntity {

	@Column(nullable = false)
	private String name;

	@JsonIgnore // JSON'a çevirirken görevleri getirme, döngüye gireriz.
	@OneToMany(mappedBy = "project")
	private List<Task> tasks;

	@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "client_id")
	private Client client;

	@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "manager_id")
	private Employee manager;

	@Column(columnDefinition = "TEXT")
	private String description;

	@Column(precision = 12, scale = 2) // Bütçe alanı
	private BigDecimal budget;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private ProjectStatus status; // PENDING, ACTIVE vb.

	@Column(name = "start_date")
	private LocalDate startDate;

	@Column(name = "due_date")
	private LocalDate dueDate;
}