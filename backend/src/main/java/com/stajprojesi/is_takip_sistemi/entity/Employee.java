package com.stajprojesi.is_takip_sistemi.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.stajprojesi.is_takip_sistemi.enums.Gender;
import com.stajprojesi.is_takip_sistemi.enums.MaritalStatus;
import com.stajprojesi.is_takip_sistemi.enums.Role;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "employees")
@AttributeOverride(name = "id", column = @Column(name = "employee_id"))
public class Employee extends BaseEntity {

	@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;

    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

    @Column(name = "profile_image_url")
    private String profileImageUrl;

    @Column(name = "national_id", length = 11)
    private String nationalId;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Enumerated(EnumType.STRING)
    @Column(name = "marital_status")
    private MaritalStatus maritalStatus;

    @Column(columnDefinition = "TEXT")
    private String address;

    @Column(name = "last_login")
    private LocalDateTime lastLogin;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Column(name = "job_title", length = 100)
    private String jobTitle;

    @Column(precision = 10, scale = 2) // Decimal(10,2) için
    private BigDecimal salary;

    @Column(name = "hire_date")
    private LocalDate hireDate;

    @Column(name = "is_active")
    private Boolean isActive = true; // Tinyint(1) genellikle Boolean mapped edilir

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role; // ADMIN, MANAGER, EMPLOYEE
}