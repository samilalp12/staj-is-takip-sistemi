package com.stajprojesi.is_takip_sistemi.controller;

import com.stajprojesi.is_takip_sistemi.entity.Employee;
import com.stajprojesi.is_takip_sistemi.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {

	private final EmployeeRepository employeeRepository;

	// Giriş yapan kullanıcının bilgilerini getir
	@GetMapping("/me")
	public ResponseEntity<Employee> getMyProfile() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		String email = auth.getName();

		Employee employee = employeeRepository.findByEmail(email)
				.orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));

		return ResponseEntity.ok(employee);
	}

	// Tüm çalışanları listele (Dropdown için)
	@GetMapping
	public ResponseEntity<List<Employee>> getAllEmployees() {
		return ResponseEntity.ok(employeeRepository.findAll());
	}
}