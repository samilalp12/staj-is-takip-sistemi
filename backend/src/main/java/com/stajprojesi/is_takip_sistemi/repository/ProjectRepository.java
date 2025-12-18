package com.stajprojesi.is_takip_sistemi.repository;

import com.stajprojesi.is_takip_sistemi.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {

	// Müşteriye ait projeler
	List<Project> findByClientId(Long clientId);

	// Yöneticisi X olan projeler
	List<Project> findByManagerId(Long managerId);
}