package com.stajprojesi.is_takip_sistemi.repository;

import com.stajprojesi.is_takip_sistemi.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // Spring buna bakıp otomatik SQL yazar: "SELECT * FROM employees WHERE email = ?"
    Optional<Employee> findByEmail(String email);

    // Giriş yaparken kullanacağız: Email var mı kontrolü
    boolean existsByEmail(String email);
}