package com.stajprojesi.is_takip_sistemi.controller;

import com.stajprojesi.is_takip_sistemi.dto.TaskRequest;
import com.stajprojesi.is_takip_sistemi.dto.TaskUpdateRequest;
import com.stajprojesi.is_takip_sistemi.entity.Task;
import com.stajprojesi.is_takip_sistemi.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
// @CrossOrigin notasyonunu sildik çünkü SecurityConfig'de hallettik.
public class TaskController {

	private final TaskService taskService;

	// Yeni Görev Ekle
	@PostMapping
	public ResponseEntity<Task> createTask(@RequestBody TaskRequest request) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String email = authentication.getName();
		return ResponseEntity.ok(taskService.createTask(request, email));
	}

	// Tüm Görevleri Getir (Admin vs için)
	@GetMapping
	public ResponseEntity<List<Task>> getAllTasks() {
		return ResponseEntity.ok(taskService.getAllTasks());
	}

	// Bana Atanan Görevleri Getir
	@GetMapping("/my-tasks")
	public ResponseEntity<List<Task>> getMyTasks() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String email = authentication.getName();
		return ResponseEntity.ok(taskService.getTasksAssignedToUser(email));
	}

	// Görev Güncelle
	@PutMapping("/{taskId}")
	public ResponseEntity<Task> updateTask(@PathVariable Long taskId, @RequestBody TaskUpdateRequest request) {
		return ResponseEntity.ok(taskService.updateTask(taskId, request));
	}

	// Görev Sil
	@DeleteMapping("/{taskId}")
	public ResponseEntity<String> deleteTask(@PathVariable Long taskId) {
		taskService.deleteTask(taskId);
		return ResponseEntity.ok("Görev başarıyla silindi.");
	}

	// Başlat / Durdur
	@PostMapping("/{taskId}/start")
	public ResponseEntity<Task> startTask(@PathVariable Long taskId) {
		return ResponseEntity.ok(taskService.startTask(taskId));
	}

	@PostMapping("/{taskId}/stop")
	public ResponseEntity<Task> stopTask(@PathVariable Long taskId) {
		return ResponseEntity.ok(taskService.stopTask(taskId));
	}
}