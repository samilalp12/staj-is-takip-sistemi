package com.stajprojesi.is_takip_sistemi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stajprojesi.is_takip_sistemi.entity.TimeLog;

public interface TimeLogRepository extends JpaRepository<TimeLog, Long> {
	// Bir göreve ait olup henüz BİTİŞ saati girilmemiş (yani çalışan) kaydı bul
	Optional<TimeLog> findByTaskIdAndEndTimeIsNull(Long taskId);
}
